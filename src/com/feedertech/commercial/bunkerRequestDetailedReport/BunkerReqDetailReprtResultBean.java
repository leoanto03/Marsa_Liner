package com.feedertech.commercial.bunkerRequestDetailedReport;

import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BunkerReqDetailReprtResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private BunkerReqDetailReprtBean BunkerReqDetailReprtBean;

	private List<BunkerReqDetailReprtBean> lPurchaseOrderBean;

	private List<BunkerReqDetailReprtBean> voyageList;

	private List<BunkerReqDetailReprtBean> physicalSupplierList;
	
	private List<Integer> sDays;

	private String accountHead;

	private String currency;

	private float ExchangeRate;

	private String invoiceNumber;

	private String companyName;

	private double tlAmount;

	private double tlUsd;

	private double amt;

	private double usd;

	private String voyage;

	private String vessel;

	private String subGrpCode;

	private String subGrpType;

	private int slNo;

	private String narration;

	public List<BunkerReqDetailReprtBean> getlPurchaseOrderBean() {
		return lPurchaseOrderBean;
	}

	public void setlPurchaseOrderBean(List<BunkerReqDetailReprtBean> list) {
		this.lPurchaseOrderBean = list;
	}

	/**
	 * @return the BunkerReqDetailReprtBean
	 */
	public BunkerReqDetailReprtBean getPurchaseOrderBean() {
		return BunkerReqDetailReprtBean;
	}

	/**
	 * @param BunkerReqDetailReprtBean
	 *            the BunkerReqDetailReprtBean to set
	 */
	public void setPurchaseOrderBean(BunkerReqDetailReprtBean BunkerReqDetailReprtBean) {
		this.BunkerReqDetailReprtBean = BunkerReqDetailReprtBean;
	}

	public List<BunkerReqDetailReprtBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<BunkerReqDetailReprtBean> voyageList) {
		this.voyageList = voyageList;
	}

	public String getAccountHead() {
		return accountHead;
	}

	public void setAccountHead(String accountHead) {
		this.accountHead = accountHead;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public float getExchangeRate() {
		return ExchangeRate;
	}

	public void setExchangeRate(float exchangeRate) {
		ExchangeRate = exchangeRate;
	}

	public String getInvoiceNumber() {
		return invoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		this.invoiceNumber = invoiceNumber;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public double getTlAmount() {
		return tlAmount;
	}

	public void setTlAmount(double tlAmount) {
		this.tlAmount = tlAmount;
	}

	public double getTlUsd() {
		return tlUsd;
	}

	public void setTlUsd(double tlUsd) {
		this.tlUsd = tlUsd;
	}

	public double getAmt() {
		return amt;
	}

	public void setAmt(double amt) {
		this.amt = amt;
	}

	public double getUsd() {
		return usd;
	}

	public void setUsd(double usd) {
		this.usd = usd;
	}

	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getSubGrpCode() {
		return subGrpCode;
	}

	public void setSubGrpCode(String subGrpCode) {
		this.subGrpCode = subGrpCode;
	}

	public String getSubGrpType() {
		return subGrpType;
	}

	public void setSubGrpType(String subGrpType) {
		this.subGrpType = subGrpType;
	}

	public int getSlNo() {
		return slNo;
	}

	public void setSlNo(int slNo) {
		this.slNo = slNo;
	}

	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	public List<BunkerReqDetailReprtBean> getPhysicalSupplierList() {
		return physicalSupplierList;
	}

	public void setPhysicalSupplierList(List<BunkerReqDetailReprtBean> physicalSupplierList) {
		this.physicalSupplierList = physicalSupplierList;
	}
 
	public List<Integer> getsDays() {
		return sDays;
	}

	public void setsDays(List<Integer> sDays) {
		this.sDays = sDays;
	}

	 
}
