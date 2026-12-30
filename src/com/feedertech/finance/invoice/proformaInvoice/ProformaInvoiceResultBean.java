package com.feedertech.finance.invoice.proformaInvoice;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.invoice.InvoiceIssuerProfile;
import com.feedertech.operations.documentation.BillOfLaddingBean;

public class ProformaInvoiceResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<ProformaInvoiceBean> listinvoiceBean;


	private List<ProformaInvoiceBean> vesselList;
	
	private List<ProformaInvoiceBean> payerList;

	private List<ProformaInvoiceBean> customerList;
	
	private List<ProformaInvoice> missingContainerList;
	
	private String payerForIndiaBankDetails;

	private InvoiceIssuerProfile issuerProfile;

	public InvoiceIssuerProfile getIssuerProfile() {
		return issuerProfile;
	}

	public void setIssuerProfile(InvoiceIssuerProfile issuerProfile) {
		this.issuerProfile = issuerProfile;
	}
	
	private List<ProformaInvoice> invoiceList;
	

	private List<ProformaInvoiceBean> invoiceGenerateList;
	
	public List<ProformaInvoiceBean> getInvoiceGenerateList() {
		return invoiceGenerateList;
	}

	public void setInvoiceGenerateList(List<ProformaInvoiceBean> invoiceGenerateList) {
		this.invoiceGenerateList = invoiceGenerateList;
	}

	public List<ProformaInvoiceBean> getInvoiceBean() {
		return listinvoiceBean;
	}

	public void setInvoiceBean(List<ProformaInvoiceBean> listinvoiceBean) {
		this.listinvoiceBean = listinvoiceBean;
	}

	private List<ProformaInvoice> searchList;
	private ProformaInvoice invoice;

	public List<ProformaInvoice> getSearchList() {
		return searchList;
	}

	public void setSearchList(List<ProformaInvoice> searchList) {
		this.searchList = searchList;
	}

	public ProformaInvoice getInvoice() {
		return invoice;
	}

	public void setInvoice(ProformaInvoice invoice) {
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

	private List<ProformaInvoiceBean> SavInvcBean;

	public List<ProformaInvoiceBean> getSavInvcBean() {
		return SavInvcBean;
	}

	public void setSavInvcBean(List<ProformaInvoiceBean> savInvcBean) {
		SavInvcBean = savInvcBean;
	}

	public List<ProformaInvoiceBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<ProformaInvoiceBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<ProformaInvoiceBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<ProformaInvoiceBean> customerList) {
		this.customerList = customerList;
	}

	public List<ProformaInvoice> getMissingContainerList() {
		return missingContainerList;
	}

	public void setMissingContainerList(List<ProformaInvoice> missingContainerList) {
		this.missingContainerList = missingContainerList;
	}

	public List<ProformaInvoiceBean> getPayerList() {
		return payerList;
	}

	public void setPayerList(List<ProformaInvoiceBean> payerList) {
		this.payerList = payerList;
	}

	public String getPayerForIndiaBankDetails() {
		return payerForIndiaBankDetails;
	}

	public void setPayerForIndiaBankDetails(String payerForIndiaBankDetails) {
		this.payerForIndiaBankDetails = payerForIndiaBankDetails;
	}

	public List<ProformaInvoice> getInvoiceList() {
		return invoiceList;
	}

	public void setInvoiceList(List<ProformaInvoice> invoiceList) {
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

	
}
