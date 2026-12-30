package com.feedertech.finance.invoice.invoicegenerate;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class InvoiceGenerateResultBean extends BasicResultBean {

	private static final long serialVersionUID = 1L;

	private List<SelectivityBean> lInvoiceGenarateService;
	private List<SelectivityBean> lInvoiceGenarateVessel;
	private List<SelectivityBean> lInvoiceGenarateVoyage;
	private List<SelectivityBean> lInvoiceGenaratePol;
	private List<SelectivityBean> lInvoiceGenaratePod;
	private List<SelectivityBean> lInvoiceGenarateSlot;
	private List<SelectivityBean> lInvoiceGenarateCustomer;
	private List<SelectivityBean> lInvoiceGenarateDefaultVoyage;
	private List lInvoiceGenarateShowList;
	private List lCountryCodeForInvoice;

	private String printList;
	private String lpo;
	private String companyName;
	private String service;
	private String activity;

	private boolean checkalt;
	private boolean checkalt1;
	private String messages;
	private static String SubmitVesselName;
	private static String SubmitVoyageId;
	private String Company;
	private String TaxStatus;
	private String Mlo;
	private String setSlot;
	private String SubmitShortMlo = null;
	private String SubmitShortSlot = null;
	private String SubmitMlo = null;
	private String submitPayer = null;
	private String submitShortPayer = null;
	private String submitPol = null;
	private String submitPod = null;
	private String SubmitSlot = null;
	private String SubmitSubSlot = null;
	private String SubmitBlno = null;
	private String submitWoNo = null;
	private String submitQuotWoNo = null;
	private String SubmitHidBlno = null;
	private String SubmitQuotationNo = null;
	private String submitSailingDate = null;
	private String submitCurrency = null;
	private String quoteCurrency = null;
	private String quoteCurrencyExRate = null;
	private String submitex_rate = null;
	private String SubmitTranshipment = null;
	private String SubmitQuotRemarks = null;
	private String SubmitFLSRemarks = null;
	private String SubmitQuotContainerType = null;
	private String SubmitQuotContainerTypeBilling = null;
	private String Imco_flag = null;
	private String Flexi_flag = null;
	private static String countryPayment = null;
	private static List SubmitInvoceGenerateList;
	private static List invoceList;
	private String companyCode;
	private String check;
	private String submitDisableMode;

	private String InvoiceShortMlo;
	private String InvoiceMlo;
	private String InvoicePayer;
	private String InvoiceShortPayer;
	private String InvoicePol;
	private String InvoicePod;
	private String InvoiceSlot;
	private String InvoiceShortSlot;
	private String InvoiceQuotNo;
	private String InvoiceSailingDate;
	private String InvoiceCurrency;
	private String Invoiceex_rate;
	private String InvoiceTrashipment;
	private String InvoiceQuotRemarks;
	private String InvoiceAmount;
	private String InvoiceNumber;
	private String InvoiceBlno;
	private String InvoiceNoHidden;
	private static List checked;

	private String summaryPol;
	private String summaryPod;
	private String sumaryQuotationNo;
	private String currencyName;
	private String exchangeRate;
	private String summaryValidTill;
	private List containerList;
	private String summaryMlo;
	private String summaryPayer;
	private String sumaryRemarks;
	private String containerType;
	private String summarySlno;
	private List ratelist;
	private String total;
	private String surchargeName;
	private List searchContainerValueList;

	private int mtQty;
	private int ldnQty;
	private int totQty;

	private String mtAmt;
	private String ldnAmt;

	private String special;
	private String quotType;
	private String quotVoyage;
	private String quotShip;
	private String bookShip;
	
	private String quotPol;
	private String quotPod;
	
	private String payerEmail;
	private String slotAvail;
	
	private String flsPot;
	private String flsPod;
	private String quotPot;
	private String bboLoading=null;
	private String blSector;
	private String multiQuot;
	private boolean sectorFlag = false;
	private String quotPrmoc;
	private Boolean tsJalAct;
	private String stackType;
	private Boolean checkImco;
	private String submitBillingTerms;
	private boolean agent = false;


	
	
	public boolean isAgent() {
		return agent;
	}

	public void setAgent(boolean agent) {
		this.agent = agent;
	}

	public String getSubmitQuotContainerTypeBilling() {
		return SubmitQuotContainerTypeBilling;
	}

	public void setSubmitQuotContainerTypeBilling(String submitQuotContainerTypeBilling) {
		SubmitQuotContainerTypeBilling = submitQuotContainerTypeBilling;
	}

	public String getQuotType() {
		return quotType;
	}

	public void setQuotType(String quotType) {
		this.quotType = quotType;
	}

	public String getSpecial() {
		return special;
	}

	public void setSpecial(String special) {
		this.special = special;
	}

	public String getMtAmt() {
		return mtAmt;
	}

	public void setMtAmt(String mtAmt) {
		this.mtAmt = mtAmt;
	}

	public String getLdnAmt() {
		return ldnAmt;
	}

	public void setLdnAmt(String ldnAmt) {
		this.ldnAmt = ldnAmt;
	}

	public void setCheckalt(boolean checkalt) {
		this.checkalt = checkalt;
	}

	public boolean getCheckalt() {
		return checkalt;
	}

	public void setCheckalt1(boolean checkalt1) {
		this.checkalt1 = checkalt1;
	}

	public boolean getCheckalt1() {
		return checkalt1;
	}

	public void setMessages(String messages) {
		this.messages = messages;
	}

	public String getMessages() {
		return messages;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setService(String service) {
		this.service = service;
	}

	public String getService() {
		return service;
	}

	public void setActivity(String activity) {
		this.activity = activity;
	}

	public String getActivity() {
		return activity;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public List getSearchContainerValueList() {
		return searchContainerValueList;
	}

	public void setSearchContainerValueList(List searchContainerValueList) {
		this.searchContainerValueList = searchContainerValueList;
	}

	public void setTotal(String total) {
		this.total = total;
	}

	public String getTotal() {
		return total;
	}

	public List getRatelist() {
		return ratelist;
	}

	public void setRatelist(List ratelist) {
		this.ratelist = ratelist;
	}

	public String getContainerType() {
		return containerType;
	}

	public void setContainerType(String containerType) {
		this.containerType = containerType;
	}

	public String getSummaryMlo() {
		return summaryMlo;
	}

	public void setSummaryMlo(String summaryMlo) {
		this.summaryMlo = summaryMlo;
	}

	public String getSummaryPayer() {
		return summaryPayer;
	}

	public void setSummaryPayer(String summaryPayer) {
		this.summaryPayer = summaryPayer;
	}

	public String getSumaryRemarks() {
		return sumaryRemarks;
	}

	public void setSumaryRemarks(String sumaryRemarks) {
		this.sumaryRemarks = sumaryRemarks;
	}

	public String getSummaryValidTill() {
		return summaryValidTill;
	}

	public void setSummaryValidTill(String summaryValidTill) {
		this.summaryValidTill = summaryValidTill;
	}

	public List getContainerList() {
		return containerList;
	}

	public void setContainerList(List containerList) {
		this.containerList = containerList;
	}

	public String getSummaryPol() {
		return summaryPol;
	}

	public void setSummaryPol(String summaryPol) {
		this.summaryPol = summaryPol;
	}

	public String getSummaryPod() {
		return summaryPod;
	}

	public void setSummaryPod(String summaryPod) {
		this.summaryPod = summaryPod;
	}

	public String getSumaryQuotationNo() {
		return sumaryQuotationNo;
	}

	public void setSumaryQuotationNo(String sumaryQuotationNo) {
		this.sumaryQuotationNo = sumaryQuotationNo;
	}

	public String getCurrencyName() {
		return currencyName;
	}

	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}

	public String getExchangeRate() {
		return exchangeRate;
	}

	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	private List lInvoiceGenarateSummaryList;

	public List getlInvoiceGenarateSummaryList() {
		return lInvoiceGenarateSummaryList;
	}

	public void setlInvoiceGenarateSummaryList(List lInvoiceGenarateSummaryList) {
		this.lInvoiceGenarateSummaryList = lInvoiceGenarateSummaryList;
	}

	public List getlInvoiceGenarateDefaultVoyage() {
		return lInvoiceGenarateDefaultVoyage;
	}

	public void setlInvoiceGenarateDefaultVoyage(List lInvoiceGenarateDefaultVoyage) {
		this.lInvoiceGenarateDefaultVoyage = lInvoiceGenarateDefaultVoyage;
	}

	public static List getChecked() {
		return checked;
	}

	public static void setChecked(List checked) {
		InvoiceGenerateResultBean.checked = checked;
	}

	public String getInvoiceNumber() {
		return InvoiceNumber;
	}

	public void setInvoiceNumber(String invoiceNumber) {
		InvoiceNumber = invoiceNumber;
	}

	public String getInvoiceShortMlo() {
		return InvoiceShortMlo;
	}

	public void setInvoiceShortMlo(String invoiceShortMlo) {
		InvoiceShortMlo = invoiceShortMlo;
	}

	public String getInvoiceMlo() {
		return InvoiceMlo;
	}

	public void setInvoiceMlo(String invoiceMlo) {
		InvoiceMlo = invoiceMlo;
	}

	public String getInvoicePayer() {
		return InvoicePayer;
	}

	public void setInvoicePayer(String invoicePayer) {
		InvoicePayer = invoicePayer;
	}

	public String getInvoiceShortPayer() {
		return InvoiceShortPayer;
	}

	public void setInvoiceShortPayer(String invoiceShortPayer) {
		InvoiceShortPayer = invoiceShortPayer;
	}

	public String getInvoicePol() {
		return InvoicePol;
	}

	public void setInvoicePol(String invoicePol) {
		InvoicePol = invoicePol;
	}

	public String getInvoicePod() {
		return InvoicePod;
	}

	public void setInvoicePod(String invoicePod) {
		InvoicePod = invoicePod;
	}

	public String getInvoiceSlot() {
		return InvoiceSlot;
	}

	public void setInvoiceSlot(String invoiceSlot) {
		InvoiceSlot = invoiceSlot;
	}

	public String getInvoiceShortSlot() {
		return InvoiceShortSlot;
	}

	public void setInvoiceShortSlot(String invoiceShortSlot) {
		InvoiceShortSlot = invoiceShortSlot;
	}

	public String getInvoiceBlno() {
		return InvoiceBlno;
	}

	public void setInvoiceBlno(String invoiceBlno) {
		InvoiceBlno = invoiceBlno;
	}

	public String getInvoiceQuotNo() {
		return InvoiceQuotNo;
	}

	public void setInvoiceQuotNo(String invoiceQuotNo) {
		InvoiceQuotNo = invoiceQuotNo;
	}

	public String getInvoiceSailingDate() {
		return InvoiceSailingDate;
	}

	public void setInvoiceSailingDate(String invoiceSailingDate) {
		InvoiceSailingDate = invoiceSailingDate;
	}

	public String getInvoiceCurrency() {
		return InvoiceCurrency;
	}

	public void setInvoiceCurrency(String invoiceCurrency) {
		InvoiceCurrency = invoiceCurrency;
	}

	public String getInvoiceex_rate() {
		return Invoiceex_rate;
	}

	public void setInvoiceex_rate(String invoiceex_rate) {
		Invoiceex_rate = invoiceex_rate;
	}

	public String getInvoiceTrashipment() {
		return InvoiceTrashipment;
	}

	public void setInvoiceTrashipment(String invoiceTrashipment) {
		InvoiceTrashipment = invoiceTrashipment;
	}

	public String getInvoiceQuotRemarks() {
		return InvoiceQuotRemarks;
	}

	public void setInvoiceQuotRemarks(String invoiceQuotRemarks) {
		InvoiceQuotRemarks = invoiceQuotRemarks;
	}

	public List getInvoceList() {
		return invoceList;
	}

	public void setInvoceList(List invoceList) {
		this.invoceList = invoceList;
	}

	public String getSubmitQuotRemarks() {
		return SubmitQuotRemarks;
	}

	public void setSubmitQuotRemarks(String submitQuotRemarks) {
		SubmitQuotRemarks = submitQuotRemarks;
	}

	public String getSubmitFLSRemarks() {
		return SubmitFLSRemarks;
	}

	public void setSubmitFLSRemarks(String submitFLSRemarks) {
		SubmitFLSRemarks = submitFLSRemarks;
	}

	public String getImco_flag() {
		return Imco_flag;
	}

	public void setImco_flag(String imco_flag) {
		Imco_flag = imco_flag;
	}

	public String getFlexi_flag() {
		return Flexi_flag;
	}

	public void setFlexi_flag(String flexi_flag) {
		Flexi_flag = flexi_flag;
	}

	public String getSubmitHidBlno() {
		return SubmitHidBlno;
	}

	public void setSubmitHidBlno(String submitHidBlno) {
		SubmitHidBlno = submitHidBlno;
	}

	public String getSubmitQuotationNo() {
		return SubmitQuotationNo;
	}

	public void setSubmitQuotationNo(String submitQuotationNo) {
		SubmitQuotationNo = submitQuotationNo;
	}

	public String getSubmitSailingDate() {
		return submitSailingDate;
	}

	public void setSubmitSailingDate(String submitSailingDate) {
		this.submitSailingDate = submitSailingDate;
	}

	public String getMlo() {
		return Mlo;
	}

	public String getTaxStatus() {
		return TaxStatus;
	}

	public void setTaxStatus(String taxStatus) {
		TaxStatus = taxStatus;
	}

	public String getCompany() {
		return Company;
	}

	public void setCompany(String company) {
		Company = company;
	}

	public String getSubmitVoyageId() {
		return SubmitVoyageId;
	}

	public void setSubmitVoyageId(String submitVoyageId) {
		SubmitVoyageId = submitVoyageId;
	}

	public List<SelectivityBean> getlInvoiceGenaratePol() {
		return lInvoiceGenaratePol;
	}

	public void setlInvoiceGenaratePol(List<SelectivityBean> lInvoiceGenaratePol) {
		this.lInvoiceGenaratePol = lInvoiceGenaratePol;
	}

	public List<SelectivityBean> getlInvoiceGenaratePod() {
		return lInvoiceGenaratePod;
	}

	public void setlInvoiceGenaratePod(List<SelectivityBean> lInvoiceGenaratePod) {
		this.lInvoiceGenaratePod = lInvoiceGenaratePod;
	}

	public List<SelectivityBean> getlInvoiceGenarateVoyage() {
		return lInvoiceGenarateVoyage;
	}

	public void setlInvoiceGenarateVoyage(List<SelectivityBean> lInvoiceGenarateVoyage) {
		this.lInvoiceGenarateVoyage = lInvoiceGenarateVoyage;
	}

	public List<SelectivityBean> getlInvoiceGenarateService() {
		return lInvoiceGenarateService;
	}

	public void setlInvoiceGenarateService(List<SelectivityBean> lInvoiceGenarateService) {
		this.lInvoiceGenarateService = lInvoiceGenarateService;
	}

	public List<SelectivityBean> getlInvoiceGenarateVessel() {
		return lInvoiceGenarateVessel;
	}

	public void setlInvoiceGenarateVessel(List<SelectivityBean> lInvoiceGenarateVessel) {
		this.lInvoiceGenarateVessel = lInvoiceGenarateVessel;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<SelectivityBean> getlInvoiceGenarateSlot() {
		return lInvoiceGenarateSlot;
	}

	public void setlInvoiceGenarateSlot(List<SelectivityBean> lInvoiceGenarateSlot) {
		this.lInvoiceGenarateSlot = lInvoiceGenarateSlot;
	}

	public List<SelectivityBean> getlInvoiceGenarateCustomer() {
		return lInvoiceGenarateCustomer;
	}

	public void setlInvoiceGenarateCustomer(List<SelectivityBean> lInvoiceGenarateCustomer) {
		this.lInvoiceGenarateCustomer = lInvoiceGenarateCustomer;
	}

	public List getlCountryCodeForInvoice() {
		return lCountryCodeForInvoice;
	}

	public void setlCountryCodeForInvoice(List lCountryCodeForInvoice) {
		this.lCountryCodeForInvoice = lCountryCodeForInvoice;
	}

	public static String getSubmitVesselName() {
		return SubmitVesselName;
	}

	public String getSetSlot() {
		return setSlot;
	}

	public void setSetSlot(String setSlot) {
		this.setSlot = setSlot;
	}

	public void setSubmitVesselName(String submitVesselName) {
		SubmitVesselName = submitVesselName;
	}

	public void setMlo(String mlo) {
		Mlo = mlo;
	}

	public String getInvoiceNoHidden() {
		return InvoiceNoHidden;
	}

	public void setInvoiceNoHidden(String invoiceNoHidden) {
		InvoiceNoHidden = invoiceNoHidden;
	}

	public String getSubmitShortMlo() {
		return SubmitShortMlo;
	}

	public void setSubmitShortMlo(String submitShortMlo) {
		SubmitShortMlo = submitShortMlo;
	}

	public String getSubmitShortSlot() {
		return SubmitShortSlot;
	}

	public void setSubmitShortSlot(String submitShortSlot) {
		SubmitShortSlot = submitShortSlot;
	}

	public String getSubmitMlo() {
		return SubmitMlo;
	}

	public void setSubmitMlo(String submitMlo) {
		SubmitMlo = submitMlo;
	}

	public String getSubmitPayer() {
		return submitPayer;
	}

	public void setSubmitPayer(String submitPayer) {
		this.submitPayer = submitPayer;
	}

	public String getSubmitShortPayer() {
		return submitShortPayer;
	}

	public void setSubmitShortPayer(String submitShortPayer) {
		this.submitShortPayer = submitShortPayer;
	}

	public String getSubmitPod() {
		return submitPod;
	}

	public void setSubmitPod(String submitPod) {
		this.submitPod = submitPod;
	}

	public String getSubmitPol() {
		return submitPol;
	}

	public void setSubmitPol(String submitPol) {
		this.submitPol = submitPol;
	}

	public String getSubmitSlot() {
		return SubmitSlot;
	}

	public void setSubmitSlot(String submitSlot) {
		SubmitSlot = submitSlot;
	}

	public String getSubmitBlno() {
		return SubmitBlno;
	}

	public void setSubmitBlno(String submitBlno) {
		SubmitBlno = submitBlno;
	}

	
	public String getSubmitWoNo() {
		return submitWoNo;
	}

	public void setSubmitWoNo(String submitWoNo) {
		this.submitWoNo = submitWoNo;
	}

	public String getSubmitCurrency() {
		return submitCurrency;
	}

	public void setSubmitCurrency(String submitCurrency) {
		this.submitCurrency = submitCurrency;
	}

	public void setSubmitex_rate(String submitex_rate) {
		this.submitex_rate = submitex_rate;
	}

	public String getSubmitex_rate() {
		return submitex_rate;
	}

	public String getSubmitTranshipment() {
		return SubmitTranshipment;
	}

	public static List getSubmitInvoceGenerateList() {
		return SubmitInvoceGenerateList;
	}

	public void setSubmitInvoceGenerateList(List submitInvoceGenerateList) {
		SubmitInvoceGenerateList = submitInvoceGenerateList;
	}

	public void setSubmitTranshipment(String submitTranshipment) {
		SubmitTranshipment = submitTranshipment;
	}

	public List getlInvoiceGenarateShowList() {
		return lInvoiceGenarateShowList;
	}

	public void setlInvoiceGenarateShowList(List lInvoiceGenarateShowList) {
		this.lInvoiceGenarateShowList = lInvoiceGenarateShowList;
	}

	public static String getCountryPayment() {
		return countryPayment;
	}

	public void setCountryPayment(String countryPayment) {
		this.countryPayment = countryPayment;
	}

	public String getInvoiceAmount() {
		return InvoiceAmount;
	}

	public void setInvoiceAmount(String invoiceAmount) {
		InvoiceAmount = invoiceAmount;
	}

	public String getSurchargeName() {
		return surchargeName;
	}

	public void setSurchargeName(String surchargeName) {
		this.surchargeName = surchargeName;
	}

	public String getSummarySlno() {
		return summarySlno;
	}

	public void setSummarySlno(String summarySlno) {
		this.summarySlno = summarySlno;
	}

	public String getSubmitDisableMode() {
		return submitDisableMode;
	}

	public void setSubmitDisableMode(String submitDisableMode) {
		this.submitDisableMode = submitDisableMode;
	}

	public String getLpo() {
		return lpo;
	}

	public void setLpo(String lpo) {
		this.lpo = lpo;
	}

	public String getPrintList() {
		return printList;
	}

	public void setPrintList(String printList) {
		this.printList = printList;
	}

	public int getMtQty() {
		return mtQty;
	}

	public void setMtQty(int mtQty) {
		this.mtQty = mtQty;
	}

	public int getLdnQty() {
		return ldnQty;
	}

	public void setLdnQty(int ldnQty) {
		this.ldnQty = ldnQty;
	}

	public int getTotQty() {
		return totQty;
	}

	public void setTotQty(int totQty) {
		this.totQty = totQty;
	}

	public String getSubmitSubSlot() {
		return SubmitSubSlot;
	}

	public void setSubmitSubSlot(String submitSubSlot) {
		SubmitSubSlot = submitSubSlot;
	}

	public String getQuotPol() {
		return quotPol;
	}

	public void setQuotPol(String quotPol) {
		this.quotPol = quotPol;
	}

	public String getQuotPod() {
		return quotPod;
	}

	public void setQuotPod(String quotPod) {
		this.quotPod = quotPod;
	}

	public String getQuotShip() {
		return quotShip;
	}

	public void setQuotShip(String quotShip) {
		this.quotShip = quotShip;
	}

	public String getBookShip() {
		return bookShip;
	}

	public void setBookShip(String bookShip) {
		this.bookShip = bookShip;
	}

	public String getPayerEmail() {
		return payerEmail;
	}

	public void setPayerEmail(String payerEmail) {
		this.payerEmail = payerEmail;
	}

	public String getSlotAvail() {
		return slotAvail;
	}

	public void setSlotAvail(String slotAvail) {
		this.slotAvail = slotAvail;
	}

	public String getFlsPot() {
		return flsPot;
	}

	public void setFlsPot(String flsPot) {
		this.flsPot = flsPot;
	}

	public String getQuotPot() {
		return quotPot;
	}

	public void setQuotPot(String quotPot) {
		this.quotPot = quotPot;
	}

	public String getFlsPod() {
		return flsPod;
	}

	public void setFlsPod(String flsPod) {
		this.flsPod = flsPod;
	}

	public String getBboLoading() {
		return bboLoading;
	}

	public void setBboLoading(String bboLoading) {
		this.bboLoading = bboLoading;
	}

	public String getQuotVoyage() {
		return quotVoyage;
	}

	public void setQuotVoyage(String quotVoyage) {
		this.quotVoyage = quotVoyage;
	}

	public String getBlSector() {
		return blSector;
	}

	public void setBlSector(String blSector) {
		this.blSector = blSector;
	}

	public boolean isSectorFlag() {
		return sectorFlag;
	}

	public void setSectorFlag(boolean sectorFlag) {
		this.sectorFlag = sectorFlag;
	}

	public String getMultiQuot() {
		return multiQuot;
	}

	public void setMultiQuot(String multiQuot) {
		this.multiQuot = multiQuot;
	}

	public String getQuotPrmoc() {
		return quotPrmoc;
	}

	public void setQuotPrmoc(String quotPrmoc) {
		this.quotPrmoc = quotPrmoc;
	}

	public String getStackType() {
		return stackType;
	}

	public void setStackType(String stackType) {
		this.stackType = stackType;
	}

	public String getSubmitQuotContainerType() {
		return SubmitQuotContainerType;
	}

	public void setSubmitQuotContainerType(String submitQuotContainerType) {
		SubmitQuotContainerType = submitQuotContainerType;
	}

	public Boolean getCheckImco() {
		return checkImco;
	}

	public void setCheckImco(Boolean checkImco) {
		this.checkImco = checkImco;
	}

	public String getSubmitBillingTerms() {
		return submitBillingTerms;
	}

	public void setSubmitBillingTerms(String submitBillingTerms) {
		this.submitBillingTerms = submitBillingTerms;
	}

	public String getQuoteCurrency() {
		return quoteCurrency;
	}

	public void setQuoteCurrency(String quoteCurrency) {
		this.quoteCurrency = quoteCurrency;
	}

	public String getQuoteCurrencyExRate() {
		return quoteCurrencyExRate;
	}

	public void setQuoteCurrencyExRate(String quoteCurrencyExRate) {
		this.quoteCurrencyExRate = quoteCurrencyExRate;
	}

	public String getSubmitQuotWoNo() {
		return submitQuotWoNo;
	}

	public void setSubmitQuotWoNo(String submitQuotWoNo) {
		this.submitQuotWoNo = submitQuotWoNo;
	}

	public Boolean getTsJalAct() {
		return tsJalAct;
	}

	public void setTsJalAct(Boolean tsJalAct) {
		this.tsJalAct = tsJalAct;
	}
	
	

}
