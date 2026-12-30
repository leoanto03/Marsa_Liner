package com.feedertech.finance.invoice.purchaseinvoice;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PurchaseInvoiceResultBean extends BasicResultBean implements Serializable {

	private List<PurchaseInvoiceListBean> objPuInvHdrLstBean;
	private List<PurchaseInvoiceListBean> objPuInvHdrLstBeanAll;

	private String purchaseInvoiceNo;
	private List<PurchaseInvoiceListBean> lcbrBean;
	private String purchaseinvoiceno;

	public String getPurchaseinvoiceno() {
		return purchaseinvoiceno;
	}

	public void setPurchaseinvoiceno(String purchaseinvoiceno) {
		this.purchaseinvoiceno = purchaseinvoiceno;
	}

	private List<PrintPurchaseInvoiceBean> lBulkPIBean;
	
	private PurchaseInvoiceDetailBean purchaseInvoiceDetailBean;
	private List<PurchaseInvoiceListBean> lPurchaseInovicependingBean;
	private String accountType;
	
	
	
	public String getAccountType() {
		return accountType;
	}

	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}

	/**
	 * @return the objPuInvHdrLstBean
	 */
	
	
	public List<PurchaseInvoiceListBean> getObjPuInvHdrLstBean() {
		return objPuInvHdrLstBean;
	}

	public List<PurchaseInvoiceListBean> getlPurchaseInovicependingBean() {
		return lPurchaseInovicependingBean;
	}

	public void setlPurchaseInovicependingBean(List<PurchaseInvoiceListBean> lPurchaseInovicependingBean) {
		this.lPurchaseInovicependingBean = lPurchaseInovicependingBean;
	}

	/**
	 * @param objPuInvHdrLstBean
	 *            the objPuInvHdrLstBean to set
	 */
	public void setObjPuInvHdrLstBean(List<PurchaseInvoiceListBean> objPuInvHdrLstBean) {
		this.objPuInvHdrLstBean = objPuInvHdrLstBean;
	}

	public String getPurchaseInvoiceNo() {
		return purchaseInvoiceNo;
	}

	public void setPurchaseInvoiceNo(String purchaseInvoiceNo) {
		this.purchaseInvoiceNo = purchaseInvoiceNo;
	}

	public List<PrintPurchaseInvoiceBean> getlBulkPIBean() {
		return lBulkPIBean;
	}

	public void setlBulkPIBean(List<PrintPurchaseInvoiceBean> lBulkPIBean) {
		this.lBulkPIBean = lBulkPIBean;
	}

	public List<PurchaseInvoiceListBean> getObjPuInvHdrLstBeanAll() {
		return objPuInvHdrLstBeanAll;
	}

	public void setObjPuInvHdrLstBeanAll(List<PurchaseInvoiceListBean> objPuInvHdrLstBeanAll) {
		this.objPuInvHdrLstBeanAll = objPuInvHdrLstBeanAll;
	}

	public List<PurchaseInvoiceListBean> getLcbrBean() {
		return lcbrBean;
	}

	public void setLcbrBean(List<PurchaseInvoiceListBean> lcbrBean) {
		this.lcbrBean = lcbrBean;
	}

	public PurchaseInvoiceDetailBean getPurchaseInvoiceDetailBean() {
		return purchaseInvoiceDetailBean;
	}

	public void setPurchaseInvoiceDetailBean(PurchaseInvoiceDetailBean purchaseInvoiceDetailBean) {
		this.purchaseInvoiceDetailBean = purchaseInvoiceDetailBean;
	}
	
	private String purchaseInvoiceNoForDraft;

	public String getPurchaseInvoiceNoForDraft() {
		return purchaseInvoiceNoForDraft;
	}

	public void setPurchaseInvoiceNoForDraft(String purchaseInvoiceNoForDraft) {
		this.purchaseInvoiceNoForDraft = purchaseInvoiceNoForDraft;
	}
	
	
}
