package com.feedertech.finance.invoice.invoicegenerate;

import java.util.ArrayList;

public class InvoicePrint {

	private String portSeq;
	private String coBean;
	private String coBeanFlag;

	private String woflag = null;
	private String wonum;

	private String taxValue;
	private String mloId;

	private String company;

	private String voyageIdwithdir;

	private String surchargeId;

	private String select;

	private double grandTotal;

	private String payerId;

	private ArrayList ratelist = new ArrayList();

	private ArrayList container = new ArrayList();

	private ArrayList idList = new ArrayList();
	private ArrayList nameList = new ArrayList();

	private float total;
	private String validTill;

	private String usdWords;

	private String aedWords;

	private String quotation;

	private boolean active;

	private double currencyFrom;

	private double currencyTo;

	private String mloName;

	private String payerName;

	private String quotationNo;

	private String containerType;

	private ArrayList quotationList = new ArrayList();

	private ArrayList vesselIdList = new ArrayList();

	private ArrayList vesselNameList = new ArrayList();

	private ArrayList voyageIdList = new ArrayList();

	private ArrayList portList = new ArrayList();

	private ArrayList slotNameList = new ArrayList();

	private ArrayList slotList = new ArrayList();

	private ArrayList mloList = new ArrayList();

	private ArrayList mloNameList = new ArrayList();

	private ArrayList blList = new ArrayList();

	private String slotAc;

	private String pol;

	private String loadingPort;

	private String pod;

	private String pot;

	private String currencyName;

	private String exchangeRate;

	private String blNo;

	private String invoiceNo;

	private String invoiceDate;

	private String vesselId;

	private String voyageId;

	private String mlo;

	private String payer;

	private int slNo;

	private String accountHead;

	private String surchargeName;

	private double amountUSD;

	private double amountAED;

	private String strAmountAED;

	private String strAmountUSD;

	private double totalUSD;

	// Holds tht total amount in AED
	private double totalAED;

	// Holds the amount with appropriate fraction part
	private String strTotalAED;

	// Holds the amount with appropriate fraction part
	private String strTotalUSD;

	// Holds the type of currency
	// DB Field:
	private String currency;

	// Holds the address
	// DB Field:
	private String address1;
	private String location;

	// Holds the address
	// DB Field
	private String address2;

	// Holds the address
	// DB Field:
	private String address3;

	// Holds the fax no
	// DB Field:
	private String faxNo;

	// Holds the phone no
	// DB Field:
	private String phoneNo;

	// Holds the sailing date
	// DB Field
	private String sailingDate;

	// Holds the title
	// DB Field:
	private String title;

	// Holds the title
	// DB Field:
	private String service;

	// Holds list of invoice nos
	// DB Field:
	private ArrayList invoiceNoList = new ArrayList();

	// Holds month
	private int month;

	// Holds the day
	private int day;

	// Holds the year
	private int year;

	// Holds month
	private int toMonth;

	// Holds month
	private int invoiceMonth;

	// Holds the day
	private int toDay;

	// Holds the year
	private int toYear;

	// Holds the Bill of lading date
	private String blDate;

	// Holds the message
	private String msg;

	// Holds the remarks
	private String remarks;
	private String locationCode;
	private String officeName = null;
	private String locationname = null;
	private String footeraddr = null;
	private String footerph_no = null;
	private String footerfax_no = null;
	private String footermail = null;

	private String closingVoyageFlag = null;

	private boolean check = false;
	private boolean active1 = false;
	private boolean select1 = false;

	// done by anbu
	private String searchVessel = null;
	private ArrayList searchVesselCodeList = new ArrayList();
	private ArrayList searchVesselNameList = new ArrayList();

	private String searchVoyage = null;
	private ArrayList searchVoyageCodeList = new ArrayList();
	private String searchMloName = null;
	private String searchMloCode = null;

	private String searchQuoteNo = null;

	// holds for service based invoice
	private String serviceCode = null;
	private String serviceName = null;
	private String activity = null;

	private String invContainerCount = null;
	private String slotContainerCount = null;
	private String differenceFlag = null;
	private String differenceFlag1 = null;

	// Off invoice
	private String loadingId = null;
	private String locationId;
	private String subInvoice;
	private String bookingReqId = null;
	private int fmMonth;
	private int fmDay;
	private int fmYear;

	// by harsha for holding payment country
	private String paymentCenter = null;

	// end

	// Code added for entering the reason at 17.3.15
	private String needReason;
	private String reasonText;
	private String slotVariance;
	// end
	// ADDED 19-03-2015
	private String mandatory = null;

	private String loginlocationName;
	
	private Boolean allInRate;

	// END

	/**
	 * Return a string representing the business object that delineates all of
	 * the object attributes.
	 * 
	 * @return Represents the business object that delineates all of the object
	 *         attributes
	 */

	public String getLoadingId() {
		return loadingId;
	}

	public void setLoadingId(String loadingId) {
		this.loadingId = loadingId;
	}

	public String getBookingReqId() {
		return bookingReqId;
	}

	public void setBookingReqId(String bookingReqId) {
		this.bookingReqId = bookingReqId;
	}

	public int getFmMonth() {
		return fmMonth;
	}

	public void setFmMonth(int fmMonth) {
		this.fmMonth = fmMonth;
	}

	public int getFmDay() {
		return fmDay;
	}

	public void setFmDay(int fmDay) {
		this.fmDay = fmDay;
	}

	public int getFmYear() {
		return fmYear;
	}

	public void setFmYear(int fmYear) {
		this.fmYear = fmYear;
	}

	@Override
	public String toString() {
		StringBuffer buff = new StringBuffer();
		buff.append("Invoice No" + invoiceNo + "\n");
		return buff.toString();
	}

	/**
	 * @return invoiceNo
	 */
	public String getInvoiceNo() {
		return invoiceNo;
	}

	/**
	 * @return invoiceNoList list of invoice nos
	 */
	public ArrayList getInvoiceNoList() {
		return invoiceNoList;
	}

	/**
	 * @param invoiceNo
	 */
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	/**
	 * @param invoiceNoList
	 *            list of invoice nos
	 */
	public void setInvoiceNoList(ArrayList invoiceNoList) {
		this.invoiceNoList = invoiceNoList;
	}

	/**
	 * @return invoiceDate
	 */
	public String getInvoiceDate() {
		return invoiceDate;
	}

	/**
	 * @return vesselId
	 */
	public String getVesselId() {
		return vesselId;
	}

	/**
	 * @return voyageId
	 */
	public String getVoyageId() {
		return voyageId;
	}

	/**
	 * @param invoiceDate
	 */
	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	/**
	 * @param vesselId
	 */
	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	/**
	 * @param voyageId
	 */
	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	/**
	 * @return accountHead name
	 */
	public String getAccountHead() {
		return accountHead;
	}

	/**
	 * @return amountAED amount in local currency
	 */
	public double getAmountAED() {
		return amountAED;
	}

	/**
	 * @return amountUSD amount in US Currency
	 */
	public double getAmountUSD() {
		return amountUSD;
	}

	/**
	 * @return mlo main line operator name
	 */
	public String getMlo() {
		return mlo;
	}

	/**
	 * @return payer payer name
	 */
	public String getPayer() {
		return payer;
	}

	/**
	 * @return slNo serial no
	 */
	public int getSlNo() {
		return slNo;
	}

	/**
	 * @return surchargeName
	 */
	public String getSurchargeName() {
		return surchargeName;
	}

	/**
	 * @param accountHead
	 *            name
	 */
	public void setAccountHead(String accountHead) {
		this.accountHead = accountHead;
	}

	/**
	 * @param amountAED
	 *            amount in local currency
	 */
	public void setAmountAED(double amountAED) {
		this.amountAED = amountAED;
	}

	/**
	 * @param amountUSD
	 *            amount in US Currency
	 */
	public void setAmountUSD(double amountUSD) {
		this.amountUSD = amountUSD;
	}

	/**
	 * @param mlo
	 *            main line operator name
	 */
	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	/**
	 * @param payer
	 *            name
	 */
	public void setPayer(String payer) {
		this.payer = payer;
	}

	/**
	 * @param slNo
	 *            serial no
	 */
	public void setSlNo(int slNo) {
		this.slNo = slNo;
	}

	/**
	 * @param surchargeName
	 */
	public void setSurchargeName(String surchargeName) {
		this.surchargeName = surchargeName;
	}

	/**
	 * @return totalAED Total amount in AED
	 */
	public double getTotalAED() {
		return totalAED;
	}

	/**
	 * @return totalUSD Total amount in US currency
	 */
	public double getTotalUSD() {
		return totalUSD;
	}

	/**
	 * @param totalAED
	 *            Total amount in local currency
	 */
	public void setTotalAED(double totalAED) {
		this.totalAED = totalAED;
	}

	/**
	 * @param totalUSD
	 *            Total amount in USD
	 */
	public void setTotalUSD(double totalUSD) {
		this.totalUSD = totalUSD;
	}

	/**
	 * @return currency type of currency
	 */
	public String getCurrency() {
		return currency;
	}

	/**
	 * @param currency
	 *            type of currency
	 */
	public void setCurrency(String currency) {
		this.currency = currency;
	}

	/**
	 * @return address1 payer address
	 */
	public String getAddress1() {
		return address1;
	}

	/**
	 * @return address2 payer address
	 */
	public String getAddress2() {
		return address2;
	}

	/**
	 * @return address3 payer address
	 */
	public String getAddress3() {
		return address3;
	}

	/**
	 * @return faxNo payer fax no
	 */
	public String getFaxNo() {
		return faxNo;
	}

	/**
	 * @return phoneNo payer phone no
	 */
	public String getPhoneNo() {
		return phoneNo;
	}

	/**
	 * @param address1
	 *            payer address
	 */
	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	/**
	 * @param address2
	 *            payer address
	 */
	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	/**
	 * @param address3
	 *            payer address
	 */
	public void setAddress3(String address3) {
		this.address3 = address3;
	}

	/**
	 * @param faxNo
	 *            payer fax no
	 */
	public void setFaxNo(String faxNo) {
		this.faxNo = faxNo;
	}

	/**
	 * @param phoneNo
	 *            payer phone no
	 */
	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}

	/**
	 * @return sailingDate
	 */
	public String getSailingDate() {
		return sailingDate;
	}

	/**
	 * @param sailingDate
	 */
	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	/**
	 * @return blNo bill of lading no
	 */
	public String getBlNo() {
		return blNo;
	}

	/**
	 * @param blNo
	 *            bill of lading no
	 */
	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}

	/**
	 * @return title
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * @param title
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * @return exchangeRate
	 */
	public String getExchangeRate() {
		return exchangeRate;
	}

	/**
	 * @param string
	 */
	public void setExchangeRate(String string) {
		this.exchangeRate = string;
	}

	/**
	 * @return currencyName
	 */
	public String getCurrencyName() {
		return currencyName;
	}

	/**
	 * @param currencyName
	 */
	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}

	/**
	 * @return mloList list of main line operator names
	 */
	public ArrayList getMloList() {
		return mloList;
	}

	/**
	 * @return pol port of loading name
	 */
	public String getPol() {
		return pol;
	}

	/**
	 * @return portList list of port names
	 */
	public ArrayList getPortList() {
		return portList;
	}

	/**
	 * @return slotAc slot name
	 */
	public String getSlotAc() {
		return slotAc;
	}

	/**
	 * @return slotList list of slot names
	 */
	public ArrayList getSlotList() {
		return slotList;
	}

	/**
	 * @return vesselIdList list of vessel ids
	 */
	public ArrayList getVesselIdList() {
		return vesselIdList;
	}

	/**
	 * @return vesselNameList list of vessel names
	 */
	public ArrayList getVesselNameList() {
		return vesselNameList;
	}

	/**
	 * @return voyageIdList list of voyage ids
	 */
	public ArrayList getVoyageIdList() {
		return voyageIdList;
	}

	/**
	 * @param mloList
	 *            list of main line operator names
	 */
	public void setMloList(ArrayList mloList) {
		this.mloList = mloList;
	}

	/**
	 * @param pol
	 *            loading port name
	 */
	public void setPol(String pol) {
		this.pol = pol;
	}

	/**
	 * @param portList
	 *            list of port names
	 */
	public void setPortList(ArrayList portList) {
		this.portList = portList;
	}

	/**
	 * @param slotAc
	 *            slot name
	 */
	public void setSlotAc(String slotAc) {
		this.slotAc = slotAc;
	}

	/**
	 * @param slotList
	 *            list of slot names
	 */
	public void setSlotList(ArrayList slotList) {
		this.slotList = slotList;
	}

	/**
	 * @param vesselIdList
	 *            list of vessel ids
	 */
	public void setVesselIdList(ArrayList vesselIdList) {
		this.vesselIdList = vesselIdList;
	}

	/**
	 * @param vesselNameList
	 *            list of vesse names
	 */
	public void setVesselNameList(ArrayList vesselNameList) {
		this.vesselNameList = vesselNameList;
	}

	/**
	 * @param voyageIdList
	 *            list of vessel ids
	 */
	public void setVoyageIdList(ArrayList voyageIdList) {
		this.voyageIdList = voyageIdList;
	}

	/**
	 * @return blList list of bill of lading no's
	 */
	public ArrayList getBlList() {
		return blList;
	}

	/**
	 * @param blList
	 *            list of bill of lading no's
	 */
	public void setBlList(ArrayList blList) {
		this.blList = blList;
	}

	/**
	 * @return quotation list list of quotation no's
	 */
	public ArrayList getQuotationList() {
		return quotationList;
	}

	/**
	 * @return quotationNo
	 */
	public String getQuotationNo() {
		return quotationNo;
	}

	/**
	 * @param quotationList
	 *            list of quotation no's
	 */
	public void setQuotationList(ArrayList quotationList) {
		this.quotationList = quotationList;
	}

	/**
	 * @param quotationNo
	 */
	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}

	/**
	 * @return slotNameList list of slot names
	 */
	public ArrayList getSlotNameList() {
		return slotNameList;
	}

	/**
	 * @param slotNameList
	 *            list of slot names
	 */
	public void setSlotNameList(ArrayList slotNameList) {
		this.slotNameList = slotNameList;
	}

	/**
	 * @return mloNameList list of main line opertor names
	 */
	public ArrayList getMloNameList() {
		return mloNameList;
	}

	/**
	 * @param mloNameList
	 *            list of main line opertor names
	 */
	public void setMloNameList(ArrayList mloNameList) {
		this.mloNameList = mloNameList;
	}

	/**
	 * @return loadingPort
	 */
	public String getLoadingPort() {
		return loadingPort;
	}

	/**
	 * @return pod discharge port names
	 */
	public String getPod() {
		return pod;
	}

	/**
	 * @return pot transhipment port name
	 */
	public String getPot() {
		return pot;
	}

	/**
	 * @param loadingPort
	 */
	public void setLoadingPort(String loadingPort) {
		this.loadingPort = loadingPort;
	}

	/**
	 * @param pod
	 *            discharge port name
	 */
	public void setPod(String pod) {
		this.pod = pod;
	}

	/**
	 * @param pot
	 *            transhipment port name
	 */
	public void setPot(String pot) {
		this.pot = pot;
	}

	/**
	 * @return mloName main line operator name
	 */
	public String getMloName() {
		return mloName;
	}

	/**
	 * @return payerName
	 */
	public String getPayerName() {
		return payerName;
	}

	/**
	 * @return validTill validity time of quotation
	 */
	public String getValidTill() {
		return validTill;
	}

	/**
	 * @param mloName
	 *            main line operator name
	 */
	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	/**
	 * @param payerName
	 */
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}

	/**
	 * @param validTill
	 *            validity time of quotation
	 */
	public void setValidTill(String validTill) {
		this.validTill = validTill;
	}

	public double getCurrencyFrom() {
		return currencyFrom;
	}

	/**
	 * @return currencyTo maximum exchange rate of currency
	 */
	public double getCurrencyTo() {
		return currencyTo;
	}

	/**
	 * @param currencyFrom
	 *            minimum exchange rate of currency
	 */
	public void setCurrencyFrom(double currencyFrom) {
		this.currencyFrom = currencyFrom;
	}

	/**
	 * @param currencyTo
	 *            maximum exchange rate of currency
	 */
	public void setCurrencyTo(double currencyTo) {
		this.currencyTo = currencyTo;
	}

	/**
	 * @return containerType type of container
	 */
	public String getContainerType() {
		return containerType;
	}

	/**
	 * @param containerType
	 *            type of container
	 */
	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}

	/**
	 * @return active active status
	 */
	public boolean isActive() {
		return active;
	}

	/**
	 * @param active
	 *            active status
	 */
	public void setActive(boolean active) {
		this.active = active;
	}

	/**
	 * @return quotation quotation no
	 */
	public String getQuotation() {
		return quotation;
	}

	/**
	 * @param quotation
	 *            quotation no
	 */
	public void setQuotation(String quotation) {
		this.quotation = quotation;
	}

	/**
	 * @return aedWords local currency amount in words
	 */
	public String getAedWords() {
		return aedWords;
	}

	/**
	 * @return usdWords US currency amount in words
	 */
	public String getUsdWords() {
		return usdWords;
	}

	/**
	 * @param aedWords
	 *            local currency amount in words
	 */
	public void setAedWords(String aedWords) {
		this.aedWords = aedWords;
	}

	/**
	 * @param usdWords
	 *            US currency amount in words
	 */
	public void setUsdWords(String usdWords) {
		this.usdWords = usdWords;
	}

	/**
	 * @return rateList list of rate and quantities
	 */
	public ArrayList getRatelist() {
		return ratelist;
	}

	/**
	 * @param rateList
	 *            list of rate and quantities
	 */
	public void setRatelist(ArrayList ratelist) {
		this.ratelist = ratelist;
	}

	/**
	 * @return day
	 */
	public int getDay() {
		return day;
	}

	/**
	 * @return month
	 */
	public int getMonth() {
		return month;
	}

	/**
	 * @return year
	 */
	public int getYear() {
		return year;
	}

	/**
	 * @param day
	 */
	public void setDay(int day) {
		this.day = day;
	}

	/**
	 * @param month
	 */
	public void setMonth(int month) {
		this.month = month;
	}

	/**
	 * @param year
	 */
	public void setYear(int year) {
		this.year = year;
	}

	/**
	 * @return mloId main line operator id
	 */
	public String getMloId() {
		return mloId;
	}

	/**
	 * @return payerId
	 */
	public String getPayerId() {
		return payerId;
	}

	/**
	 * @param mloId
	 *            main line operator id
	 */
	public void setMloId(String mloId) {
		this.mloId = mloId;
	}

	/**
	 * @param payerId
	 */
	public void setPayerId(String payerId) {
		this.payerId = payerId;
	}

	/**
	 * @return surchargeId
	 */
	public String getSurchargeId() {
		return surchargeId;
	}

	/**
	 * @param surchargeId
	 */
	public void setSurchargeId(String surchargeId) {
		this.surchargeId = surchargeId;
	}

	/**
	 * @return blDate bill of lading date
	 */
	public String getBlDate() {
		return blDate;
	}

	/**
	 * @param blDate
	 *            bill of lading date
	 */
	public void setBlDate(String blDate) {
		this.blDate = blDate;
	}

	/**
	 * @return grandTotal
	 */
	public double getGrandTotal() {
		return grandTotal;
	}

	/**
	 * @param grandTotal
	 */
	public void setGrandTotal(double grandTotal) {
		this.grandTotal = grandTotal;
	}

	/**
	 * @return strAmountAED
	 */
	public String getStrAmountAED() {
		return strAmountAED;
	}

	/**
	 * @return strAmountUSD
	 */
	public String getStrAmountUSD() {
		return strAmountUSD;
	}

	/**
	 * @return strTotalAED
	 */
	public String getStrTotalAED() {
		return strTotalAED;
	}

	/**
	 * @return strTotalUSD
	 */
	public String getStrTotalUSD() {
		return strTotalUSD;
	}

	/**
	 * @param strAmountAED
	 */
	public void setStrAmountAED(String strAmountAED) {
		this.strAmountAED = strAmountAED;
	}

	/**
	 * @param strAmountUSD
	 */
	public void setStrAmountUSD(String strAmountUSD) {
		this.strAmountUSD = strAmountUSD;
	}

	/**
	 * @param strTotalAED
	 */
	public void setStrTotalAED(String strTotalAED) {
		this.strTotalAED = strTotalAED;
	}

	/**
	 * @param strTotalUSD
	 */
	public void setStrTotalUSD(String strTotalUSD) {
		this.strTotalUSD = strTotalUSD;
	}

	/**
	 * @return toDay
	 */
	public int getToDay() {
		return toDay;
	}

	/**
	 * @return toMonth
	 */
	public int getToMonth() {
		return toMonth;
	}

	/**
	 * @return toYear
	 */
	public int getToYear() {
		return toYear;
	}

	/**
	 * @param toDay
	 */
	public void setToDay(int toDay) {
		this.toDay = toDay;
	}

	/**
	 * @param toMonth
	 */
	public void setToMonth(int toMonth) {
		this.toMonth = toMonth;
	}

	/**
	 * @param toYear
	 */
	public void setToYear(int toYear) {
		this.toYear = toYear;
	}

	/**
	 * @return invoiceMonth
	 */
	public int getInvoiceMonth() {
		return invoiceMonth;
	}

	/**
	 * @param invoiceMonth
	 */
	public void setInvoiceMonth(int invoiceMonth) {
		this.invoiceMonth = invoiceMonth;
	}

	/**
	 * @return service
	 */
	public String getService() {
		return service;
	}

	/**
	 * @param service
	 */
	public void setService(String service) {
		this.service = service;
	}

	/**
	 * @return container
	 */
	public ArrayList getContainer() {
		return container;
	}

	/**
	 * @param container
	 */
	public void setContainer(ArrayList container) {
		this.container = container;
	}

	/**
	 * @return msg
	 */
	public String getMsg() {
		return msg;
	}

	/**
	 * @param msg
	 */
	public void setMsg(String msg) {
		this.msg = msg;
	}

	/**
	 * @return remarks
	 */
	public String getRemarks() {
		return remarks;
	}

	/**
	 * @param remarks
	 */
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	/**
	 * @return total
	 */
	public float getTotal() {
		return total;
	}

	/**
	 * @param total
	 */
	public void setTotal(float total) {
		this.total = total;
	}

	/**
	 * @return select
	 */
	public String getSelect() {
		return select;
	}

	/**
	 * @param string
	 */
	public void setSelect(String select) {
		this.select = select;
	}

	/**
	 * @return idList
	 */
	public ArrayList getIdList() {
		return idList;
	}

	/**
	 * @return nameList
	 */
	public ArrayList getNameList() {
		return nameList;
	}

	/**
	 * @param idList
	 */
	public void setIdList(ArrayList idList) {
		this.idList = idList;
	}

	/**
	 * @param nameList
	 */
	public void setNameList(ArrayList nameList) {
		this.nameList = nameList;
	}

	/**
	 * @return location
	 */
	public String getLocation() {
		return location;
	}

	/**
	 * @param location
	 */
	public void setLocation(String location) {
		this.location = location;
	}

	/**
	 * @return
	 */
	public String getFooteraddr() {
		return footeraddr;
	}

	/**
	 * @return
	 */
	public String getFooterfax_no() {
		return footerfax_no;
	}

	/**
	 * @return
	 */
	public String getFootermail() {
		return footermail;
	}

	/**
	 * @return
	 */
	public String getFooterph_no() {
		return footerph_no;
	}

	/**
	 * @return
	 */
	public String getLocationCode() {
		return locationCode;
	}

	/**
	 * @return
	 */
	public String getLocationname() {
		return locationname;
	}

	/**
	 * @return
	 */
	public String getOfficeName() {
		return officeName;
	}

	/**
	 * @param string
	 */
	public void setFooteraddr(String footeraddr) {
		this.footeraddr = footeraddr;
	}

	/**
	 * @param string
	 */
	public void setFooterfax_no(String footerfax_no) {
		this.footerfax_no = footerfax_no;
	}

	/**
	 * @param string
	 */
	public void setFootermail(String footermail) {
		this.footermail = footermail;
	}

	/**
	 * @param string
	 */
	public void setFooterph_no(String footerph_no) {
		this.footerph_no = footerph_no;
	}

	/**
	 * @param string
	 */
	public void setLocationCode(String locationCode) {
		this.locationCode = locationCode;
	}

	/**
	 * @param string
	 */
	public void setLocationname(String locationname) {
		this.locationname = locationname;
	}

	/**
	 * @param string
	 */
	public void setOfficeName(String officeName) {
		this.officeName = officeName;
	}

	/**
	 * @return
	 */
	public String getClosingVoyageFlag() {
		return closingVoyageFlag;
	}

	/**
	 * @param string
	 */
	public void setClosingVoyageFlag(String string) {
		closingVoyageFlag = string;
	}

	/**
	 * @return
	 */
	public String getSearchVessel() {
		return searchVessel;
	}

	/**
	 * @return
	 */
	public ArrayList getSearchVesselCodeList() {
		return searchVesselCodeList;
	}

	/**
	 * @return
	 */
	public ArrayList getSearchVesselNameList() {
		return searchVesselNameList;
	}

	/**
	 * @param string
	 */
	public void setSearchVessel(String string) {
		searchVessel = string;
	}

	/**
	 * @param list
	 */
	public void setSearchVesselCodeList(ArrayList list) {
		searchVesselCodeList = list;
	}

	/**
	 * @param list
	 */
	public void setSearchVesselNameList(ArrayList list) {
		searchVesselNameList = list;
	}

	/**
	 * @return
	 */
	public String getSearchVoyage() {
		return searchVoyage;
	}

	/**
	 * @return
	 */
	public ArrayList getSearchVoyageCodeList() {
		return searchVoyageCodeList;
	}

	/**
	 * @param string
	 */
	public void setSearchVoyage(String string) {
		searchVoyage = string;
	}

	/**
	 * @param list
	 */
	public void setSearchVoyageCodeList(ArrayList list) {
		searchVoyageCodeList = list;
	}

	/**
	 * @return
	 */
	public String getSearchMloCode() {
		return searchMloCode;
	}

	/**
	 * @return
	 */
	public String getSearchMloName() {
		return searchMloName;
	}

	/**
	 * @param string
	 */
	public void setSearchMloCode(String string) {
		searchMloCode = string;
	}

	/**
	 * @param string
	 */
	public void setSearchMloName(String string) {
		searchMloName = string;
	}

	/**
	 * @return
	 */
	public String getActivity() {
		return activity;
	}

	/**
	 * @return
	 */
	public String getServiceName() {
		return serviceName;
	}

	/**
	 * @param string
	 */
	public void setActivity(String string) {
		activity = string;
	}

	/**
	 * @param string
	 */
	public void setServiceName(String string) {
		serviceName = string;
	}

	/**
	 * @return
	 */
	public String getDifferenceFlag() {
		return differenceFlag;
	}

	/**
	 * @return
	 */
	public String getInvContainerCount() {
		return invContainerCount;
	}

	/**
	 * @return
	 */
	public String getSlotContainerCount() {
		return slotContainerCount;
	}

	/**
	 * @param string
	 */
	public void setDifferenceFlag(String string) {
		differenceFlag = string;
	}

	/**
	 * @param string
	 */
	public void setInvContainerCount(String string) {
		invContainerCount = string;
	}

	/**
	 * @param string
	 */
	public void setSlotContainerCount(String string) {
		slotContainerCount = string;
	}

	/**
	 * @return
	 */
	public String getServiceCode() {
		return serviceCode;
	}

	/**
	 * @param string
	 */
	public void setServiceCode(String string) {
		serviceCode = string;
	}

	/**
	 * @return
	 */
	public String getCompany() {
		return company;
	}

	/**
	 * @param string
	 */
	public void setCompany(String company) {
		this.company = company;
	}

	/**
	 * @return
	 */
	public String getVoyageIdwithdir() {
		return voyageIdwithdir;
	}

	/**
	 * @param string
	 */
	public void setVoyageIdwithdir(String voyageIdwithdir) {
		this.voyageIdwithdir = voyageIdwithdir;
	}

	/**
	 * @return
	 */
	public boolean isActive1() {
		return active1;
	}

	/**
	 * @return
	 */
	public boolean isCheck() {
		return check;
	}

	/**
	 * @return
	 */
	public boolean isSelect1() {
		return select1;
	}

	/**
	 * @param b
	 */
	public void setActive1(boolean active1) {
		this.active1 = active1;
	}

	/**
	 * @param b
	 */
	public void setCheck(boolean check) {
		this.check = check;
	}

	/**
	 * @param b
	 */
	public void setSelect1(boolean select1) {
		this.select1 = select1;
	}

	/**
	 * @return
	 */
	public String getTaxValue() {
		return taxValue;
	}

	/**
	 * @param string
	 */
	public void setTaxValue(String string) {
		taxValue = string;
	}

	/**
	 * @return
	 */
	public String getSearchQuoteNo() {
		return searchQuoteNo;
	}

	/**
	 * @param string
	 */
	public void setSearchQuoteNo(String string) {
		searchQuoteNo = string;
	}

	/**
	 * @return
	 */
	public String getWoflag() {
		return woflag;
	}

	/**
	 * @return
	 */
	public String getWonum() {
		return wonum;
	}

	/**
	 * @param string
	 */
	public void setWoflag(String string) {
		woflag = string;
	}

	/**
	 * @param string
	 */
	public void setWonum(String string) {
		wonum = string;
	}

	/**
	 * @return
	 */
	public String getDifferenceFlag1() {
		return differenceFlag1;
	}

	/**
	 * @param string
	 */
	public void setDifferenceFlag1(String differenceFlag1) {
		this.differenceFlag1 = differenceFlag1;
	}

	/**
	 * @return
	 */
	public String getPaymentCenter() {
		return paymentCenter;
	}

	/**
	 * @param string
	 */
	public void setPaymentCenter(String string) {
		paymentCenter = string;
	}

	/**
	 * @return
	 */
	public String getLocationId() {
		return locationId;
	}

	/**
	 * @param string
	 */
	public void setLocationId(String string) {
		locationId = string;
	}

	/**
	 * @return
	 */
	public String getSubInvoice() {
		return subInvoice;
	}

	/**
	 * @param string
	 */
	public void setSubInvoice(String string) {
		subInvoice = string;
	}

	/**
	 * @return
	 */
	public String getNeedReason() {
		return needReason;
	}

	/**
	 * @return
	 */
	public String getReasonText() {
		return reasonText;
	}

	/**
	 * @param string
	 */
	public void setNeedReason(String string) {
		needReason = string;
	}

	/**
	 * @param string
	 */
	public void setReasonText(String string) {
		reasonText = string;
	}

	/**
	 * @return
	 */
	public String getMandatory() {
		return mandatory;
	}

	/**
	 * @param string
	 */
	public void setMandatory(String string) {
		mandatory = string;
	}

	/**
	 * @return
	 */
	public String getCoBean() {
		return coBean;
	}

	/**
	 * @return
	 */
	public String getCoBeanFlag() {
		return coBeanFlag;
	}

	/**
	 * @param string
	 */
	public void setCoBean(String string) {
		coBean = string;
	}

	/**
	 * @param string
	 */
	public void setCoBeanFlag(String string) {
		coBeanFlag = string;
	}

	/**
	 * @return
	 */
	public String getLoginlocationName() {
		return loginlocationName;
	}

	/**
	 * @param string
	 */
	public void setLoginlocationName(String string) {
		loginlocationName = string;
	}

	/**
	 * @return
	 */
	public String getPortSeq() {
		return portSeq;
	}

	/**
	 * @param string
	 */
	public void setPortSeq(String string) {
		portSeq = string;
	}

	public Boolean getAllInRate() {
	    return allInRate;
	}
	public void setAllInRate(Boolean allInRate) {
	    this.allInRate = allInRate;
	}
	
	/**
	 * @return
	 */
	public String getSlotVariance() {
		return slotVariance;
	}

	/**
	 * @param string
	 */
	public void setSlotVariance(String string) {
		slotVariance = string;
	}
}
