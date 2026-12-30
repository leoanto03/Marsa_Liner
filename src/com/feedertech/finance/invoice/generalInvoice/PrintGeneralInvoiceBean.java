package com.feedertech.finance.invoice.generalInvoice;

import java.util.List;

import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.InvoiceIssuerProfile;
import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.salesmktg.quotation.QuotationFileBean;

public class PrintGeneralInvoiceBean {

	public String invoiceNo;
	public String invoiceDate;
	public String company;
	public String companyCode;
	public String companyName;
	public String blRelated;
	public String customerName;
	public String QuotationNumber;
	public String customerCode;
	public String mloCode;
	public String mloName;
	public String subject;
	public String fpod;
	public String workOrder;
	public String invoicesub;
	public String checkVATDate;
	private double totvattcamount;
	private double totvatbcamount;
	private String vatno;
	private String wo_no;
	private String dfRelated;
	private boolean ccgServiceCheck;
	private boolean sigiinvoice;
	private String loadvoyage;
    private String vattypeNew;
    private String createdt;
    private String posteddate;
    private String produuid;
    private String qrcode;
    private String qrcodefilename;
    private String qrcodepath;
    // NORMAL / AGENT / EXPRESS; EXPRESS prints the Marsa Express letterhead in place of the logo.
    private InvoiceIssuerProfile issuerProfile;

	public InvoiceIssuerProfile getIssuerProfile() {
		return issuerProfile;
	}

	public void setIssuerProfile(InvoiceIssuerProfile issuerProfile) {
		this.issuerProfile = issuerProfile;
	}
	
	
	public String getQrcode() {
		return qrcode;
	}

	public void setQrcode(String qrcode) {
		this.qrcode = qrcode;
	}

	public String getQrcodefilename() {
		return qrcodefilename;
	}

	public void setQrcodefilename(String qrcodefilename) {
		this.qrcodefilename = qrcodefilename;
	}

	public String getQrcodepath() {
		return qrcodepath;
	}

	public void setQrcodepath(String qrcodepath) {
		this.qrcodepath = qrcodepath;
	}

	public String getCreatedt() {
		return createdt;
	}

	public void setCreatedt(String createdt) {
		this.createdt = createdt;
	}

	public String getPosteddate() {
		return posteddate;
	}

	public void setPosteddate(String posteddate) {
		this.posteddate = posteddate;
	}

	public String getVattypeNew() {
		return vattypeNew;
	}

	public void setVattypeNew(String vattypeNew) {
		this.vattypeNew = vattypeNew;
	}

	public String getLoadvoyage() {
		return loadvoyage;
	}

	public void setLoadvoyage(String loadvoyage) {
		this.loadvoyage = loadvoyage;
	}

	public boolean isSigiinvoice() {
		return sigiinvoice;
	}

	public void setSigiinvoice(boolean sigiinvoice) {
		this.sigiinvoice = sigiinvoice;
	}

	public boolean isCcgServiceCheck() {
		return ccgServiceCheck;
	}

	public void setCcgServiceCheck(boolean ccgServiceCheck) {
		this.ccgServiceCheck = ccgServiceCheck;
	}

	public String getDfRelated() {
		return dfRelated;
	}

	public void setDfRelated(String dfRelated) {
		this.dfRelated = dfRelated;
	}

	public String getWo_no() {
		return wo_no;
	}

	public void setWo_no(String wo_no) {
		this.wo_no = wo_no;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getLocationName() {
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	public String getQuotationNumber() {
		return QuotationNumber;
	}

	public void setQuotationNumber(String quotationNumber) {
		this.QuotationNumber = quotationNumber;
	}

	public String currencyName;
	public String currencyCode;
	public String exchangeRate;
	public String voyage;
	public String vesselCode;
	public String locationName;
	private boolean chkvoyage;

	public boolean isChkvoyage() {
		return chkvoyage;
	}

	public void setChkvoyage(boolean chkvoyage) {
		this.chkvoyage = chkvoyage;
	}

	public String vesselName;
	public String serviceCode;
	public String serviceName;
	public int unit20;
	public int unit40;
	public String pol;
	public String pod;
	public String sailingDate;
	public String bl;
	private String location;
	public boolean isEdit;
	public String port;
	public int portSequence;
	public String accountHeadName;
	public String accountHeadCode;
	public List<GeneralInvoiceDetailBean> giDtl;
	public List<SlotMessageDtlBean> slotMsgContainerList;
	public List<SlotMessageDtlBean> stackUsageContList;
	public double TotalBCamount;
	public double TotalTCamount;
	private String customerAddress;
	private String customerAddress1;
	private String customerPhoneNo;
	private String customerFaxNo;
	private String customerEmail;
	private String companyAddress;
	private String companyPhoneNo;
	private String companyFaxNo;
	private String companyEmail;
	private String companyCurrency;
	private String invoiceCreatedUser;
	private String userCompCode;
	private String totalBCAmountInWords;
	private String totalTCAmountInWords;

	private String payerPaymentCenter;
	private String exvoyage;
	private List<QuotationFileBean> files;
	public List<Invoice> sinInvDtl;
	public Double totalBCamount1;
	public Double totalTCamount1;
	
	
	


	public Double getTotalBCamount1() {
		return totalBCamount1;
	}

	public void setTotalBCamount1(Double totalBCamount1) {
		this.totalBCamount1 = totalBCamount1;
	}

	public Double getTotalTCamount1() {
		return totalTCamount1;
	}

	public void setTotalTCamount1(Double totalTCamount1) {
		this.totalTCamount1 = totalTCamount1;
	}

	public List<Invoice> getSinInvDtl() {
		return sinInvDtl;
	}

	public void setSinInvDtl(List<Invoice> sinInvDtl) {
		this.sinInvDtl = sinInvDtl;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public String getCompany() {
		return company;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public String getBlRelated() {
		return blRelated;
	}

	public String getCustomerName() {
		return customerName;
	}

	public String getCustomerCode() {
		return customerCode;
	}

	public String getMloCode() {
		return mloCode;
	}

	public String getMloName() {
		return mloName;
	}

	public String getSubject() {
		return subject;
	}

	public String getCurrencyName() {
		return currencyName;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public String getExchangeRate() {
		return exchangeRate;
	}

	public String getVoyage() {
		return voyage;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public String getVesselName() {
		return vesselName;
	}

	public String getServiceCode() {
		return serviceCode;
	}

	public String getServiceName() {
		return serviceName;
	}

	public int getUnit20() {
		return unit20;
	}

	public int getUnit40() {
		return unit40;
	}

	public String getPol() {
		return pol;
	}

	public String getPod() {
		return pod;
	}

	public String getSailingDate() {
		return sailingDate;
	}

	public String getBl() {
		return bl;
	}

	public boolean isEdit() {
		return isEdit;
	}

	public String getPort() {
		return port;
	}

	public int getPortSequence() {
		return portSequence;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public List<GeneralInvoiceDetailBean> getGiDtl() {
		return giDtl;
	}

	public double getTotalBCamount() {
		return TotalBCamount;
	}

	public double getTotalTCamount() {
		return TotalTCamount;
	}

	public String getCustomerAddress() {
		return customerAddress;
	}

	public String getCustomerPhoneNo() {
		return customerPhoneNo;
	}

	public String getCustomerFaxNo() {
		return customerFaxNo;
	}

	public String getCustomerEmail() {
		return customerEmail;
	}

	public String getCompanyAddress() {
		return companyAddress;
	}

	public String getCompanyPhoneNo() {
		return companyPhoneNo;
	}

	public String getCompanyFaxNo() {
		return companyFaxNo;
	}

	public String getCompanyEmail() {
		return companyEmail;
	}

	public String getCompanyCurrency() {
		return companyCurrency;
	}

	public String getTotalBCAmountInWords() {
		return totalBCAmountInWords;
	}

	public String getTotalTCAmountInWords() {
		return totalTCAmountInWords;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public void setBlRelated(String blRelated) {
		this.blRelated = blRelated;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}

	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public void setCurrencyName(String currencyName) {
		this.currencyName = currencyName;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public void setExchangeRate(String exchangeRate) {
		this.exchangeRate = exchangeRate;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public void setServiceCode(String serviceCode) {
		this.serviceCode = serviceCode;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	public void setUnit20(int unit20) {
		this.unit20 = unit20;
	}

	public void setUnit40(int unit40) {
		this.unit40 = unit40;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public void setBl(String bl) {
		this.bl = bl;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public void setPortSequence(int portSequence) {
		this.portSequence = portSequence;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	public void setGiDtl(List<GeneralInvoiceDetailBean> giDtl) {
		this.giDtl = giDtl;
	}

	public void setTotalBCamount(double totalBCamount) {
		TotalBCamount = totalBCamount;
	}

	public void setTotalTCamount(double totalTCamount) {
		TotalTCamount = totalTCamount;
	}

	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}

	public void setCustomerPhoneNo(String customerPhoneNo) {
		this.customerPhoneNo = customerPhoneNo;
	}

	public void setCustomerFaxNo(String customerFaxNo) {
		this.customerFaxNo = customerFaxNo;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	public void setCompanyAddress(String companyAddress) {
		this.companyAddress = companyAddress;
	}

	public void setCompanyPhoneNo(String companyPhoneNo) {
		this.companyPhoneNo = companyPhoneNo;
	}

	public void setCompanyFaxNo(String companyFaxNo) {
		this.companyFaxNo = companyFaxNo;
	}

	public void setCompanyEmail(String companyEmail) {
		this.companyEmail = companyEmail;
	}

	public void setCompanyCurrency(String companyCurrency) {
		this.companyCurrency = companyCurrency;
	}

	public void setTotalBCAmountInWords(String totalBCAmountInWords) {
		this.totalBCAmountInWords = totalBCAmountInWords;
	}

	public void setTotalTCAmountInWords(String totalTCAmountInWords) {
		this.totalTCAmountInWords = totalTCAmountInWords;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getInvoiceCreatedUser() {
		return invoiceCreatedUser;
	}

	public void setInvoiceCreatedUser(String invoiceCreatedUser) {
		this.invoiceCreatedUser = invoiceCreatedUser;
	}

	public List<SlotMessageDtlBean> getSlotMsgContainerList() {
		return slotMsgContainerList;
	}

	public void setSlotMsgContainerList(List<SlotMessageDtlBean> slotMsgContainerList) {
		this.slotMsgContainerList = slotMsgContainerList;
	}

	public List<SlotMessageDtlBean> getStackUsageContList() {
		return stackUsageContList;
	}

	public void setStackUsageContList(List<SlotMessageDtlBean> stackUsageContList) {
		this.stackUsageContList = stackUsageContList;
	}

	public String getCustomerAddress1() {
		return customerAddress1;
	}

	public void setCustomerAddress1(String customerAddress1) {
		this.customerAddress1 = customerAddress1;
	}

	public String getPayerPaymentCenter() {
		return payerPaymentCenter;
	}

	public void setPayerPaymentCenter(String payerPaymentCenter) {
		this.payerPaymentCenter = payerPaymentCenter;
	}

	public String getExvoyage() {
		return exvoyage;
	}

	public void setExvoyage(String exvoyage) {
		this.exvoyage = exvoyage;
	}

	public List<QuotationFileBean> getFiles() {
		return files;
	}

	public void setFiles(List<QuotationFileBean> files) {
		this.files = files;
	}

	public String getInvoicesub() {
		return invoicesub;
	}

	public void setInvoicesub(String invoicesub) {
		this.invoicesub = invoicesub;
	}

	public String getCheckVATDate() {
		return checkVATDate;
	}

	public void setCheckVATDate(String checkVATDate) {
		this.checkVATDate = checkVATDate;
	}

	public double getTotvattcamount() {
		return totvattcamount;
	}

	public void setTotvattcamount(double totvattcamount) {
		this.totvattcamount = totvattcamount;
	}

	public double getTotvatbcamount() {
		return totvatbcamount;
	}

	public void setTotvatbcamount(double totvatbcamount) {
		this.totvatbcamount = totvatbcamount;
	}

	public String getVatno() {
		return vatno;
	}

	public void setVatno(String vatno) {
		this.vatno = vatno;
	}

	

	public String getUserCompCode() {
		return userCompCode;
	}

	public void setUserCompCode(String userCompCode) {
		this.userCompCode = userCompCode;
	}

	public String getWorkOrder() {
		return workOrder;
	}

	public void setWorkOrder(String workOrder) {
		this.workOrder = workOrder;
	}
	
	private String ccFlag;

	public String getCcFlag() {
		return ccFlag;
	}

	public void setCcFlag(String ccFlag) {
		this.ccFlag = ccFlag;
	}

	public String getProduuid() {
		return produuid;
	}

	public void setProduuid(String produuid) {
		this.produuid = produuid;
	}

}
