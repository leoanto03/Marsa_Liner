package com.feedertech.finance.invoice;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.documentation.BillOfLaddingBean;

public class InvoiceResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<InvoiceBean> listinvoiceBean;

	private List<InvoiceBean> vesselList;
	
	private List<InvoiceBean> payerList;

	private List<InvoiceBean> customerList;
	private List<Invoice> missingContainerList;
	
	private String payerForIndiaBankDetails;
	
	private List<Invoice> invoiceList;
	private List<BillOfLaddingBean> printBLListDyn;
	private InvoiceIssuerProfile issuerProfile;

	public InvoiceIssuerProfile getIssuerProfile() {
		return issuerProfile;
	}

	public void setIssuerProfile(InvoiceIssuerProfile issuerProfile) {
		this.issuerProfile = issuerProfile;
	}
	
	public List<InvoiceBean> getInvoiceBean() {
		return listinvoiceBean;
	}

	public void setInvoiceBean(List<InvoiceBean> listinvoiceBean) {
		this.listinvoiceBean = listinvoiceBean;
	}

	private List<Invoice> searchList;
	private Invoice invoice;

	public List<Invoice> getSearchList() {
		return searchList;
	}

	public void setSearchList(List<Invoice> searchList) {
		this.searchList = searchList;
	}

	public Invoice getInvoice() {
		return invoice;
	}

	public void setInvoice(Invoice invoice) {
		this.invoice = invoice;
	}

	private BillOfLadingBean billOfLading;
	
	private BillOfLaddingBean printBLList;
	
	private String fullPath;

	public BillOfLadingBean getBillOfLading() {
		return billOfLading;
	}

	public void setBillOfLading(BillOfLadingBean billOfLading) {
		this.billOfLading = billOfLading;
	}

	private List<SlotMessageDtlBean> slotmessageList;

	public List<SlotMessageDtlBean> getSlotmessageList() {
		return slotmessageList;
	}

	public void setSlotmessageList(List<SlotMessageDtlBean> slotmessageList) {
		this.slotmessageList = slotmessageList;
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

	private List<InvoiceBean> SavInvcBean;

	public List<InvoiceBean> getSavInvcBean() {
		return SavInvcBean;
	}

	public void setSavInvcBean(List<InvoiceBean> savInvcBean) {
		SavInvcBean = savInvcBean;
	}

	public List<InvoiceBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<InvoiceBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<InvoiceBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<InvoiceBean> customerList) {
		this.customerList = customerList;
	}

	public List<Invoice> getMissingContainerList() {
		return missingContainerList;
	}

	public void setMissingContainerList(List<Invoice> missingContainerList) {
		this.missingContainerList = missingContainerList;
	}

	public List<InvoiceBean> getPayerList() {
		return payerList;
	}

	public void setPayerList(List<InvoiceBean> payerList) {
		this.payerList = payerList;
	}

	public String getPayerForIndiaBankDetails() {
		return payerForIndiaBankDetails;
	}

	public void setPayerForIndiaBankDetails(String payerForIndiaBankDetails) {
		this.payerForIndiaBankDetails = payerForIndiaBankDetails;
	}

	public List<Invoice> getInvoiceList() {
		return invoiceList;
	}

	public void setInvoiceList(List<Invoice> invoiceList) {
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

	public List<BillOfLaddingBean> getPrintBLListDyn() {
		return printBLListDyn;
	}

	public void setPrintBLListDyn(List<BillOfLaddingBean> printBLListDyn) {
		this.printBLListDyn = printBLListDyn;
	}

	
}
