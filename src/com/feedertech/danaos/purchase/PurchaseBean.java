package com.feedertech.danaos.purchase;

import java.util.List;

public class PurchaseBean {
	private String inCode;
	private String inDate;
	private String docNo;
	private String orderCode;
	private String vessel;
	private String shipReq;
	private String delPort;
	private String delDate;
	private String supplier;
	private String currency;
	private String exchangeRate;
	private String reqCode;
	private String referenceCode;
	// view....
	List listView;
	private String department1;
	private String supplier1;
	private String invoice1;
	private String departmentNo1;
	private String shipRequestion;
	private String deliveryPort;
	private String deliveryDate1;
	private String currency1;
	private String rate1;
	private String reference1;
	private double purTotal;
	private double totalDiscount;
	private double netTotal;

	public double getPurTotal() {
		return purTotal;
	}

	public void setPurTotal(double purTotal) {
		this.purTotal = purTotal;
	}

	private List<PurchaseBean> myGrid;

	public List<PurchaseBean> getMyGrid() {
		return myGrid;
	}

	public void setMyGrid(List<PurchaseBean> myGrid) {
		this.myGrid = myGrid;
	}

	public String getDepartment1() {
		return department1;
	}

	public void setDepartment1(String department1) {
		this.department1 = department1;
	}

	public String getSupplier1() {
		return supplier1;
	}

	public void setSupplier1(String supplier1) {
		this.supplier1 = supplier1;
	}

	public String getInvoice1() {
		return invoice1;
	}

	public void setInvoice1(String invoice1) {
		this.invoice1 = invoice1;
	}

	public String getDepartmentNo1() {
		return departmentNo1;
	}

	public void setDepartmentNo1(String departmentNo1) {
		this.departmentNo1 = departmentNo1;
	}

	public String getShipRequestion() {
		return shipRequestion;
	}

	public void setShipRequestion(String shipRequestion) {
		this.shipRequestion = shipRequestion;
	}

	public String getDeliveryPort() {
		return deliveryPort;
	}

	public void setDeliveryPort(String deliveryPort) {
		this.deliveryPort = deliveryPort;
	}

	public String getDeliveryDate1() {
		return deliveryDate1;
	}

	public void setDeliveryDate1(String deliveryDate1) {
		this.deliveryDate1 = deliveryDate1;
	}

	public String getCurrency1() {
		return currency1;
	}

	public void setCurrency1(String currency1) {
		this.currency1 = currency1;
	}

	public String getRate1() {
		return rate1;
	}

	public void setRate1(String rate1) {
		this.rate1 = rate1;
	}

	public String getReference1() {
		return reference1;
	}

	public void setReference1(String reference1) {
		this.reference1 = reference1;
	}

	public String getInCode() {
		return inCode;
	}

	public void setInCode(String inCode) {
		this.inCode = inCode;
	}

	public String getInDate() {
		return inDate;
	}

	public void setInDate(String inDate) {
		this.inDate = inDate;
	}

	public String getDocNo() {
		return docNo;
	}

	public void setDocNo(String docNo) {
		this.docNo = docNo;
	}

	public String getOrderCode() {
		return orderCode;
	}

	public void setOrderCode(String orderCode) {
		this.orderCode = orderCode;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getShipReq() {
		return shipReq;
	}

	public void setShipReq(String shipReq) {
		this.shipReq = shipReq;
	}

	public String getDelPort() {
		return delPort;
	}

	public void setDelPort(String delPort) {
		this.delPort = delPort;
	}

	public String getDelDate() {
		return delDate;
	}

	public void setDelDate(String delDate) {
		this.delDate = delDate;
	}

	public String getSupplier() {
		return supplier;
	}

	public void setSupplier(String supplier) {
		this.supplier = supplier;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;

	}

	public void setMyList(List myList) {
		this.myList = myList;
	}

	public List getMyList() {
		return myList;
	}

	private List myList;

	public List getListView() {
		return listView;
	}

	public void setListView(List listView) {
		this.listView = listView;
	}

	public String getReqCode() {
		return reqCode;
	}

	public void setReqCode(String reqCode) {
		this.reqCode = reqCode;
	}

	public String getReferenceCode() {
		return referenceCode;
	}

	public void setReferenceCode(String referenceCode) {
		this.referenceCode = referenceCode;
	}

	public double getTotalDiscount() {
		return totalDiscount;
	}

	public void setTotalDiscount(double totalDiscount) {
		this.totalDiscount = totalDiscount;
	}

	public double getNetTotal() {
		return netTotal;
	}

	public void setNetTotal(double netTotal) {
		this.netTotal = netTotal;
	}

}
