package com.feedertech.finance.invoice.dfInvoice.copy;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.operations.documentation.BillOfLaddingBean;

public class DfInvoiceResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<DfInvoiceBean> listinvoiceBean;


	private List<DfInvoiceBean> vesselList;
	
	private List<DfInvoiceBean> payerList;

	private List<DfInvoiceBean> customerList;
	
	private List<DfInvoice> missingContainerList;
	
	private String payerForIndiaBankDetails;
	
	private List<DfInvoice> invoiceList;
	

	private List<DfInvoiceBean> invoiceGenerateList;
	
	private List<DfInvoiceBean> hapInvoiceGenerateList;
	private List<DfInvoiceBean> maershInvoiceGenerateList;
	private String invoiceNo;
	private String jvnumber;
	private String invDate;
	private double invAmount;
	private String quotno;
	private String fileName;
	private String filePath;
	
	
	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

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

	public List<DfInvoiceBean> getInvoiceGenerateList() {
		return invoiceGenerateList;
	}

	public void setInvoiceGenerateList(List<DfInvoiceBean> invoiceGenerateList) {
		this.invoiceGenerateList = invoiceGenerateList;
	}

	public List<DfInvoiceBean> getInvoiceBean() {
		return listinvoiceBean;
	}

	public void setInvoiceBean(List<DfInvoiceBean> listinvoiceBean) {
		this.listinvoiceBean = listinvoiceBean;
	}

	private List<DfInvoice> searchList;
	private DfInvoice invoice;

	public List<DfInvoice> getSearchList() {
		return searchList;
	}

	public void setSearchList(List<DfInvoice> searchList) {
		this.searchList = searchList;
	}

	public DfInvoice getInvoice() {
		return invoice;
	}

	public void setInvoice(DfInvoice invoice) {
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

	private List<DfInvoiceBean> SavInvcBean;

	public List<DfInvoiceBean> getSavInvcBean() {
		return SavInvcBean;
	}

	public void setSavInvcBean(List<DfInvoiceBean> savInvcBean) {
		SavInvcBean = savInvcBean;
	}

	public List<DfInvoiceBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<DfInvoiceBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<DfInvoiceBean> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<DfInvoiceBean> customerList) {
		this.customerList = customerList;
	}

	public List<DfInvoice> getMissingContainerList() {
		return missingContainerList;
	}

	public void setMissingContainerList(List<DfInvoice> missingContainerList) {
		this.missingContainerList = missingContainerList;
	}

	public List<DfInvoiceBean> getPayerList() {
		return payerList;
	}

	public void setPayerList(List<DfInvoiceBean> payerList) {
		this.payerList = payerList;
	}

	public String getPayerForIndiaBankDetails() {
		return payerForIndiaBankDetails;
	}

	public void setPayerForIndiaBankDetails(String payerForIndiaBankDetails) {
		this.payerForIndiaBankDetails = payerForIndiaBankDetails;
	}

	public List<DfInvoice> getInvoiceList() {
		return invoiceList;
	}

	public void setInvoiceList(List<DfInvoice> invoiceList) {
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

	public List<DfInvoiceBean> getHapInvoiceGenerateList() {
		return hapInvoiceGenerateList;
	}

	public void setHapInvoiceGenerateList(List<DfInvoiceBean> hapInvoiceGenerateList) {
		this.hapInvoiceGenerateList = hapInvoiceGenerateList;
	}

	public List<DfInvoiceBean> getMaershInvoiceGenerateList() {
		return maershInvoiceGenerateList;
	}

	public void setMaershInvoiceGenerateList(List<DfInvoiceBean> maershInvoiceGenerateList) {
		this.maershInvoiceGenerateList = maershInvoiceGenerateList;
	}

	
}
