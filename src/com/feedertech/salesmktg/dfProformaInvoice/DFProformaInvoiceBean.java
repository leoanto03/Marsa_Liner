package com.feedertech.salesmktg.dfProformaInvoice;

import java.util.List;

import com.feedertech.finance.invoice.Invoice;
import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.salesmktg.quotation.QuotationFileBean;


public class DFProformaInvoiceBean {
	
	private String id;
	private String text;
	
    private String vessel;
    private String fpod;
    private String customer;
    private String payer;
    private String sector;
    private String currencycode;
    private String currencyname;
    private String exchangerate;
    private String quotation;
    private String customercode;
    private String payerShortName;
    private String payerAddress;
    private String Pol;
    private String Pod;
        
    public String InvoiceNo;
	public String InvoiceDate;
	private String createdDate;
	public String Company;
	public String QuotationNumber;
	public String MloName;
	public String Subject;
	public String CurrencyCode;
	public String ExchangeRate;
	public String VesselCode;
	public String colsingFlag;
	public String VesselName;
	public String ServiceCode;
	public String ServiceName;

	public String sailingDate;
	private String voyageCode;
	private String payerCode;
	public String bl;
	public String CustomerName;
	public String CurrencyName;
	public String CompanyCode;
	public String workOrder;
	
	public String CreatedBy;
	public String ModifiedBy;
	private String createdDt;
	private String modifiedDt;
	private Double tcAmount;
	private Double bcAmount;
	private String checkVATDate;
	private String customerAddress;
	private String customerAddress1;
	private String customerPhoneNo;
	private String customerFaxNo;
	private String customerEmail;
	private String voyage;
	
	private String ccFlag;
	
	private String subAccountName;
	
	
	public boolean isEdit() {
		return isEdit;
	}
	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}
	public String getPort() {
		return port;
	}
	public void setPort(String port) {
		this.port = port;
	}
	public String getAccountHeadName() {
		return accountHeadName;
	}
	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}
	public String getAccountHeadCode() {
		return accountHeadCode;
	}
	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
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
	public String getCompanyAddress() {
		return companyAddress;
	}
	public void setCompanyAddress(String companyAddress) {
		this.companyAddress = companyAddress;
	}
	public String getCompanyPhoneNo() {
		return companyPhoneNo;
	}
	public void setCompanyPhoneNo(String companyPhoneNo) {
		this.companyPhoneNo = companyPhoneNo;
	}
	public String getCompanyFaxNo() {
		return companyFaxNo;
	}
	public void setCompanyFaxNo(String companyFaxNo) {
		this.companyFaxNo = companyFaxNo;
	}
	public String getCompanyEmail() {
		return companyEmail;
	}
	public void setCompanyEmail(String companyEmail) {
		this.companyEmail = companyEmail;
	}
	public String getCompanyCurrency() {
		return companyCurrency;
	}
	public void setCompanyCurrency(String companyCurrency) {
		this.companyCurrency = companyCurrency;
	}
	public String getInvoiceCreatedUser() {
		return invoiceCreatedUser;
	}
	public void setInvoiceCreatedUser(String invoiceCreatedUser) {
		this.invoiceCreatedUser = invoiceCreatedUser;
	}
	public String getUserCompCode() {
		return userCompCode;
	}
	public void setUserCompCode(String userCompCode) {
		this.userCompCode = userCompCode;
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
	public List<Invoice> getSinInvDtl() {
		return sinInvDtl;
	}
	public void setSinInvDtl(List<Invoice> sinInvDtl) {
		this.sinInvDtl = sinInvDtl;
	}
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
	public String vesselName;
	public String serviceCode;
	public String serviceName;
	public String pol;
	public String pod;
	public boolean isEdit;
	public String port;
	public String accountHeadName;
	public String accountHeadCode;
	public List<SlotMessageDtlBean> slotMsgContainerList;
	public List<SlotMessageDtlBean> stackUsageContList;
	private String companyAddress;
	private String companyPhoneNo;
	private String companyFaxNo;
	private String companyEmail;
	private String companyCurrency;
	private String invoiceCreatedUser;
	private String userCompCode;
	private String portSequence;
	
	public Double getTotalBCamount() {
		return TotalBCamount;
	}
	public void setTotalBCamount(Double totalBCamount) {
		TotalBCamount = totalBCamount;
	}
	public Double getTotalTCamount() {
		return TotalTCamount;
	}
	public void setTotalTCamount(Double totalTCamount) {
		TotalTCamount = totalTCamount;
	}
	public Double TotalBCamount;
	public Double TotalTCamount;
	
	public Integer getUnit20() {
		return Unit20;
	}
	public void setUnit20(Integer unit20) {
		Unit20 = unit20;
	}
	public Integer getUnit40() {
		return Unit40;
	}
	public void setUnit40(Integer unit40) {
		Unit40 = unit40;
	}
	public Integer Unit20;
	public Integer Unit40;
	private String payerPaymentCenter;
	private String exvoyage;
	public List<Invoice> sinInvDtl;
	public Double totalBCamount1;
	public Double totalTCamount1;
	
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	public String getBlRelated() {
		return blRelated;
	}
	public void setBlRelated(String blRelated) {
		this.blRelated = blRelated;
	}
	public String getCustomerCode() {
		return customerCode;
	}
	public void setCustomerCode(String customerCode) {
		this.customerCode = customerCode;
	}
	public String getMloCode() {
		return mloCode;
	}
	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}
	public String getInvoicesub() {
		return invoicesub;
	}
	public void setInvoicesub(String invoicesub) {
		this.invoicesub = invoicesub;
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
	public String getWo_no() {
		return wo_no;
	}
	public void setWo_no(String wo_no) {
		this.wo_no = wo_no;
	}
	public String getDfRelated() {
		return dfRelated;
	}
	public void setDfRelated(String dfRelated) {
		this.dfRelated = dfRelated;
	}
	public boolean isCcgServiceCheck() {
		return ccgServiceCheck;
	}
	public void setCcgServiceCheck(boolean ccgServiceCheck) {
		this.ccgServiceCheck = ccgServiceCheck;
	}
	public boolean isSigiinvoice() {
		return sigiinvoice;
	}
	public void setSigiinvoice(boolean sigiinvoice) {
		this.sigiinvoice = sigiinvoice;
	}
	public String getLoadvoyage() {
		return loadvoyage;
	}
	public void setLoadvoyage(String loadvoyage) {
		this.loadvoyage = loadvoyage;
	}
	public String getVattypeNew() {
		return vattypeNew;
	}
	public void setVattypeNew(String vattypeNew) {
		this.vattypeNew = vattypeNew;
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
	public String getProduuid() {
		return produuid;
	}
	public void setProduuid(String produuid) {
		this.produuid = produuid;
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
	public String invoiceNo;
	public String invoiceDate;
	public String company;
	public String companyCode;
	public String companyName;
	public String blRelated;
	public String customerName;
	public String customerCode;
	public String mloCode;
	public String mloName;
	public String subject;
	public String invoicesub;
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
	
	private String location;
	
	public String getTotalBCAmountInWords() {
		return totalBCAmountInWords;
	}
	public void setTotalBCAmountInWords(String totalBCAmountInWords) {
		this.totalBCAmountInWords = totalBCAmountInWords;
	}
	public String getTotalTCAmountInWords() {
		return totalTCAmountInWords;
	}
	public void setTotalTCAmountInWords(String totalTCAmountInWords) {
		this.totalTCAmountInWords = totalTCAmountInWords;
	}
	private String totalBCAmountInWords;
	private String totalTCAmountInWords;
	
	private List<QuotationFileBean> files;
	
	private List<DFProformaInvoiceDetailBean> gIDtl;
	
	private DFProformaInvoiceBean GIhdr;
	
	public List<DFProformaInvoiceBean> dfProformaInvoicesList;
	
	public List<DFProformaInvoiceBean> getDfProformaInvoicesList() {
		return dfProformaInvoicesList;
	}
	public void setDfProformaInvoicesList(List<DFProformaInvoiceBean> dfProformaInvoicesList) {
		this.dfProformaInvoicesList = dfProformaInvoicesList;
	}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public String getText() {
		return text;
	}
	public void setText(String text) {
		this.text = text;
	}
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	public String getFpod() {
		return fpod;
	}
	public void setFpod(String fpod) {
		this.fpod = fpod;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getPayer() {
		return payer;
	}
	public void setPayer(String payer) {
		this.payer = payer;
	}
	public String getSector() {
		return sector;
	}
	public void setSector(String sector) {
		this.sector = sector;
	}
	public String getCurrencycode() {
		return currencycode;
	}
	public void setCurrencycode(String currencycode) {
		this.currencycode = currencycode;
	}
	public String getCurrencyname() {
		return currencyname;
	}
	public void setCurrencyname(String currencyname) {
		this.currencyname = currencyname;
	}
	public String getExchangerate() {
		return exchangerate;
	}
	public void setExchangerate(String exchangerate) {
		this.exchangerate = exchangerate;
	}
	public String getQuotation() {
		return quotation;
	}
	public void setQuotation(String quotation) {
		this.quotation = quotation;
	}
	public String getCustomercode() {
		return customercode;
	}
	public void setCustomercode(String customercode) {
		this.customercode = customercode;
	}
	public String getPayerShortName() {
		return payerShortName;
	}
	public void setPayerShortName(String payerShortName) {
		this.payerShortName = payerShortName;
	}
	public String getPayerAddress() {
		return payerAddress;
	}
	public void setPayerAddress(String payerAddress) {
		this.payerAddress = payerAddress;
	}
	public String getInvoiceNo() {
		return InvoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		InvoiceNo = invoiceNo;
	}
	public String getInvoiceDate() {
		return InvoiceDate;
	}
	public void setInvoiceDate(String invoiceDate) {
		InvoiceDate = invoiceDate;
	}
	public String getCompany() {
		return Company;
	}
	public void setCompany(String company) {
		Company = company;
	}
	public String getQuotationNumber() {
		return QuotationNumber;
	}
	public void setQuotationNumber(String quotationNumber) {
		QuotationNumber = quotationNumber;
	}
	public String getMloName() {
		return MloName;
	}
	public void setMloName(String mloName) {
		MloName = mloName;
	}
	public String getSubject() {
		return Subject;
	}
	public void setSubject(String subject) {
		Subject = subject;
	}
	public String getCurrencyCode() {
		return CurrencyCode;
	}
	public void setCurrencyCode(String currencyCode) {
		CurrencyCode = currencyCode;
	}
	public String getExchangeRate() {
		return ExchangeRate;
	}
	public void setExchangeRate(String exchangeRate) {
		ExchangeRate = exchangeRate;
	}
	public String getVesselCode() {
		return VesselCode;
	}
	public void setVesselCode(String vesselCode) {
		VesselCode = vesselCode;
	}
	public String getColsingFlag() {
		return colsingFlag;
	}
	public void setColsingFlag(String colsingFlag) {
		this.colsingFlag = colsingFlag;
	}
	public String getVesselName() {
		return VesselName;
	}
	public void setVesselName(String vesselName) {
		VesselName = vesselName;
	}
	public String getServiceCode() {
		return ServiceCode;
	}
	public void setServiceCode(String serviceCode) {
		ServiceCode = serviceCode;
	}
	public String getServiceName() {
		return ServiceName;
	}
	public void setServiceName(String serviceName) {
		ServiceName = serviceName;
	}
	public String getSailingDate() {
		return sailingDate;
	}
	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}
	public String getVoyageCode() {
		return voyageCode;
	}
	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}
	public String getPayerCode() {
		return payerCode;
	}
	public void setPayerCode(String payerCode) {
		this.payerCode = payerCode;
	}
	public String getBl() {
		return bl;
	}
	public void setBl(String bl) {
		this.bl = bl;
	}
	public String getCustomerName() {
		return CustomerName;
	}
	public void setCustomerName(String customerName) {
		CustomerName = customerName;
	}
	public String getCurrencyName() {
		return CurrencyName;
	}
	public void setCurrencyName(String currencyName) {
		CurrencyName = currencyName;
	}
	public String getCompanyCode() {
		return CompanyCode;
	}
	public void setCompanyCode(String companyCode) {
		CompanyCode = companyCode;
	}
	public String getWorkOrder() {
		return workOrder;
	}
	public void setWorkOrder(String workOrder) {
		this.workOrder = workOrder;
	}

	public String getCreatedBy() {
		return CreatedBy;
	}
	public void setCreatedBy(String createdBy) {
		CreatedBy = createdBy;
	}
	public String getModifiedBy() {
		return ModifiedBy;
	}
	public void setModifiedBy(String modifiedBy) {
		ModifiedBy = modifiedBy;
	}
	public String getCreatedDt() {
		return createdDt;
	}
	public void setCreatedDt(String createdDt) {
		this.createdDt = createdDt;
	}
	public String getModifiedDt() {
		return modifiedDt;
	}
	public void setModifiedDt(String modifiedDt) {
		this.modifiedDt = modifiedDt;
	}
	public String getPol() {
		return Pol;
	}
	public void setPol(String pol) {
		Pol = pol;
	}
	public String getPod() {
		return Pod;
	}
	public void setPod(String pod) {
		Pod = pod;
	}
	public Double getTcAmount() {
		return tcAmount;
	}
	public void setTcAmount(Double tcAmount) {
		this.tcAmount = tcAmount;
	}
	public Double getBcAmount() {
		return bcAmount;
	}
	public void setBcAmount(Double bcAmount) {
		this.bcAmount = bcAmount;
	}
	public List<QuotationFileBean> getFiles() {
		return files;
	}
	public void setFiles(List<QuotationFileBean> files) {
		this.files = files;
	}
	public DFProformaInvoiceBean getGIhdr() {
		return GIhdr;
	}
	public void setGIhdr(DFProformaInvoiceBean gIhdr) {
		GIhdr = gIhdr;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getCheckVATDate() {
		return checkVATDate;
	}
	public void setCheckVATDate(String checkVATDate) {
		this.checkVATDate = checkVATDate;
	}
	public String getCustomerAddress() {
		return customerAddress;
	}
	public void setCustomerAddress(String customerAddress) {
		this.customerAddress = customerAddress;
	}
	public String getCustomerAddress1() {
		return customerAddress1;
	}
	public void setCustomerAddress1(String customerAddress1) {
		this.customerAddress1 = customerAddress1;
	}
	public String getCustomerPhoneNo() {
		return customerPhoneNo;
	}
	public void setCustomerPhoneNo(String customerPhoneNo) {
		this.customerPhoneNo = customerPhoneNo;
	}
	public String getCustomerFaxNo() {
		return customerFaxNo;
	}
	public void setCustomerFaxNo(String customerFaxNo) {
		this.customerFaxNo = customerFaxNo;
	}
	public String getCustomerEmail() {
		return customerEmail;
	}
	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}
	public String getPortSequence() {
		return portSequence;
	}
	public void setPortSequence(String portSequence) {
		this.portSequence = portSequence;
	}
	public String getCreatedDate() {
		return createdDate;
	}
	public void setCreatedDate(String createdDate) {
		this.createdDate = createdDate;
	}
	public String getSubAccountName() {
		return subAccountName;
	}
	public void setSubAccountName(String subAccountName) {
		this.subAccountName = subAccountName;
	}
	public String getCcFlag() {
		return ccFlag;
	}
	public void setCcFlag(String ccFlag) {
		this.ccFlag = ccFlag;
	}
	public List<DFProformaInvoiceDetailBean> getgIDtl() {
		return gIDtl;
	}
	public void setgIDtl(List<DFProformaInvoiceDetailBean> gIDtl) {
		this.gIDtl = gIDtl;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

}
