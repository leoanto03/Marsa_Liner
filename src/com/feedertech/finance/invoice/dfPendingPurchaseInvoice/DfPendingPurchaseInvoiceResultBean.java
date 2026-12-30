package com.feedertech.finance.invoice.dfPendingPurchaseInvoice;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.documentation.BillOfLaddingBean;

public class DfPendingPurchaseInvoiceResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<DfPendingPurchaseInvoiceBean> listinvoiceBean;


	private List<DfPendingPurchaseInvoiceBean> vesselList;
	
	private List<DfPendingPurchaseInvoiceBean> payerList;

	private List<DfPendingPurchaseInvoiceBean> customerList;
	
	private List<DfPendingPurchaseInvoice> missingContainerList;
	
	private String payerForIndiaBankDetails;
	
	private List<DfPendingPurchaseInvoice> invoiceList;
	

	private List<DfPendingPurchaseInvoiceBean> invoiceGenerateList;
	
	private List<DfPendingPurchaseInvoiceBean> hapInvoiceGenerateList;
	private String invoiceNo;
	private String jvnumber;
	private String invDate;
	private double invAmount;
	private String quotno;
	
	
	
	public String getQuotno() {
		return quotno;
	}

	public void setQuotno(String quotno) {
		this.quotno = quotno;
	}

	public String getInvDate() {
		return invDate;
	}

	public void setInvDate(String invDate) {
		this.invDate = invDate;
	}

	public double getInvAmount() {
		return invAmount;
	}

	public void setInvAmount(double invAmount) {
		this.invAmount = invAmount;
	}

	public String getJvnumber() {
		return jvnumber;
	}

	public void setJvnumber(String jvnumber) {
		this.jvnumber = jvnumber;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public List<DfPendingPurchaseInvoiceBean> getInvoiceGenerateList() {
		return invoiceGenerateList;
	}

	public void setInvoiceGenerateList(List<DfPendingPurchaseInvoiceBean> invoiceGenerateList) {
		this.invoiceGenerateList = invoiceGenerateList;
	}

	public List<DfPendingPurchaseInvoiceBean> getInvoiceBean() {
		return listinvoiceBean;
	}

	public void setInvoiceBean(List<DfPendingPurchaseInvoiceBean> listinvoiceBean) {
		this.listinvoiceBean = listinvoiceBean;
	}

	private List<DfPendingPurchaseInvoice> searchList;
	private DfPendingPurchaseInvoice invoice;

	public List<DfPendingPurchaseInvoice> getSearchList() {
		return searchList;
	}

	public void setSearchList(List<DfPendingPurchaseInvoice> searchList) {
		this.searchList = searchList;
	}

	public DfPendingPurchaseInvoice getInvoice() {
		return invoice;
	}

	public void setInvoice(DfPendingPurchaseInvoice invoice) {
		this.invoice = invoice;
	}

	private ProformaBillOfLadingBean billOfLading;
	
	private BillOfLaddingBean printBLList;
	
	private String fullPath;

	public ProformaBillOfLadingBean getBillOfLading() {
		return billOfLading;
	}

	public void setBillOfLading(ProformaBillOfLadingBean billOfLading) {
		this.billOfLading = billOfLading;
	}

	private String text;

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	private List containerType;

	public List getContainerType() {
		return containerType;
	}

	public void setContainerType(List rows) {
		this.containerType = rows;
	}

	private List<DfPendingPurchaseInvoiceBean> SavInvcBean;

	public List<DfPendingPurchaseInvoiceBean> getSavInvcBean() {
		return SavInvcBean;
	}

	public void setSavInvcBean(List<DfPendingPurchaseInvoiceBean> savInvcBean) {
		SavInvcBean = savInvcBean;
	}

	public List<DfPendingPurchaseInvoiceBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<DfPendingPurchaseInvoiceBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<DfPendingPurchaseInvoiceBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<DfPendingPurchaseInvoiceBean> customerList) {
		this.customerList = customerList;
	}

	public List<DfPendingPurchaseInvoice> getMissingContainerList() {
		return missingContainerList;
	}

	public void setMissingContainerList(List<DfPendingPurchaseInvoice> missingContainerList) {
		this.missingContainerList = missingContainerList;
	}

	public List<DfPendingPurchaseInvoiceBean> getPayerList() {
		return payerList;
	}

	public void setPayerList(List<DfPendingPurchaseInvoiceBean> payerList) {
		this.payerList = payerList;
	}

	public String getPayerForIndiaBankDetails() {
		return payerForIndiaBankDetails;
	}

	public void setPayerForIndiaBankDetails(String payerForIndiaBankDetails) {
		this.payerForIndiaBankDetails = payerForIndiaBankDetails;
	}

	public List<DfPendingPurchaseInvoice> getInvoiceList() {
		return invoiceList;
	}

	public void setInvoiceList(List<DfPendingPurchaseInvoice> invoiceList) {
		this.invoiceList = invoiceList;
	}

	public String getFullPath() {
		return fullPath;
	}

	public void setFullPath(String fullPath) {
		this.fullPath = fullPath;
	}

	public BillOfLaddingBean getPrintBLList() {
		return printBLList;
	}

	public void setPrintBLList(BillOfLaddingBean printBLList) {
		this.printBLList = printBLList;
	}

	public List<DfPendingPurchaseInvoiceBean> getHapInvoiceGenerateList() {
		return hapInvoiceGenerateList;
	}

	public void setHapInvoiceGenerateList(List<DfPendingPurchaseInvoiceBean> hapInvoiceGenerateList) {
		this.hapInvoiceGenerateList = hapInvoiceGenerateList;
	}

	
}
