package com.feedertech.finance.invoice.stackinvoice;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.model.UserRightsProperties;

public class StackInvoiceBean extends UserRightsProperties implements Serializable {

	private String stackusageId;
	private String custname;
	private String pol;
	private String pod;
	private String fpod;
	private String slot;
	private String subslot;
	private String stack;
	private String totalteus;
	private String mlo;
	private String validto;
	private String validfrom;
	private int d20;
	private int d40;
	private int d45;
	private int m20;
	private int m40;
	private int m45;
	private int r20;
	private int r40;
	private int oog20;
	private int oog40;
	private int ri20;
	private int ri40;
	private int imco_20;
	private int imco_40;
	private double d20RATE;
	private double d40RATE;
	private double d45RATE;
	private double m20RATE;
	private double m40RATE;
	private double m45RATE;
	private double oog20RATE;
	private double oog40RATE;
	private double ri20RATE;
	private double ri40RATE;
	private double imco_20RATE;
	private double imco_40RATE;
	private double rev;
	private String stack_cost_id;
	private String voyage;
	private String customer;
	public String currencyCode;
	private String bl_no;
	private String exvoyage;
	private double r20RATE;
	private double r40RATE;
	private String payername;
private String creditnotenumber;
private String reverseapproval;
private String stackActivityType;
private String costActivityType;
private String flag;

private String reason;
private String CREATED_BY;
private String CREATED_dt;
private String shipmentTerm;
private String stackUsage;
private boolean chkvoyage;
private int tdlCount;
private int stackCount;



	public boolean isChkvoyage() {
	return chkvoyage;
}

public void setChkvoyage(boolean chkvoyage) {
	this.chkvoyage = chkvoyage;
}

	public String getStackUsage() {
	return stackUsage;
}

public void setStackUsage(String stackUsage) {
	this.stackUsage = stackUsage;
}

	public String getShipmentTerm() {
	return shipmentTerm;
}

public void setShipmentTerm(String shipmentTerm) {
	this.shipmentTerm = shipmentTerm;
}

	public String getCREATED_BY() {
	return CREATED_BY;
}

public void setCREATED_BY(String cREATED_BY) {
	CREATED_BY = cREATED_BY;
}

public String getCREATED_dt() {
	return CREATED_dt;
}

public void setCREATED_dt(String cREATED_dt) {
	CREATED_dt = cREATED_dt;
}

	public String getReason() {
	return reason;
}

public void setReason(String reason) {
	this.reason = reason;
}

	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}

	public String getStack_cost_id() {
		return stack_cost_id;
	}

	public void setStack_cost_id(String stack_cost_id) {
		this.stack_cost_id = stack_cost_id;
	}

	public String getStackusageId() {
		return stackusageId;
	}

	public void setStackusageId(String stackusageId) {
		this.stackusageId = stackusageId;
	}

	public String getCustname() {
		return custname;
	}

	public void setCustname(String custname) {
		this.custname = custname;
	}

	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	public String getSubslot() {
		return subslot;
	}

	public void setSubslot(String subslot) {
		this.subslot = subslot;
	}

	public String getStack() {
		return stack;
	}

	public void setStack(String stack) {
		this.stack = stack;
	}

	public String getTotalteus() {
		return totalteus;
	}

	public void setTotalteus(String totalteus) {
		this.totalteus = totalteus;
	}

	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getValidto() {
		return validto;
	}

	public void setValidto(String validto) {
		this.validto = validto;
	}

	public String getValidfrom() {
		return validfrom;
	}

	public void setValidfrom(String validfrom) {
		this.validfrom = validfrom;
	}

	public int getD20() {
		return d20;
	}

	public void setD20(int d20) {
		this.d20 = d20;
	}

	public int getD40() {
		return d40;
	}

	public void setD40(int d40) {
		this.d40 = d40;
	}

	public int getD45() {
		return d45;
	}

	public void setD45(int d45) {
		this.d45 = d45;
	}

	public int getM20() {
		return m20;
	}

	public void setM20(int m20) {
		this.m20 = m20;
	}

	public int getM40() {
		return m40;
	}

	public void setM40(int m40) {
		this.m40 = m40;
	}

	public int getM45() {
		return m45;
	}

	public void setM45(int m45) {
		this.m45 = m45;
	}

	public int getR20() {
		return r20;
	}

	public void setR20(int r20) {
		this.r20 = r20;
	}

	public int getR40() {
		return r40;
	}

	public void setR40(int r40) {
		this.r40 = r40;
	}

	public int getOog20() {
		return oog20;
	}

	public void setOog20(int oog20) {
		this.oog20 = oog20;
	}

	public int getOog40() {
		return oog40;
	}

	public void setOog40(int oog40) {
		this.oog40 = oog40;
	}

	public int getRi20() {
		return ri20;
	}

	public void setRi20(int ri20) {
		this.ri20 = ri20;
	}

	public int getRi40() {
		return ri40;
	}

	public void setRi40(int ri40) {
		this.ri40 = ri40;
	}

	public int getImco_20() {
		return imco_20;
	}

	public void setImco_20(int imco_20) {
		this.imco_20 = imco_20;
	}

	public int getImco_40() {
		return imco_40;
	}

	public void setImco_40(int imco_40) {
		this.imco_40 = imco_40;
	}

	public double getD20RATE() {
		return d20RATE;
	}

	public void setD20RATE(double d20rate) {
		d20RATE = d20rate;
	}

	public double getD40RATE() {
		return d40RATE;
	}

	public void setD40RATE(double d40rate) {
		d40RATE = d40rate;
	}

	public double getD45RATE() {
		return d45RATE;
	}

	public void setD45RATE(double d45rate) {
		d45RATE = d45rate;
	}

	public double getM20RATE() {
		return m20RATE;
	}

	public void setM20RATE(double m20rate) {
		m20RATE = m20rate;
	}

	public double getM40RATE() {
		return m40RATE;
	}

	public void setM40RATE(double m40rate) {
		m40RATE = m40rate;
	}

	public double getM45RATE() {
		return m45RATE;
	}

	public void setM45RATE(double m45rate) {
		m45RATE = m45rate;
	}

	public double getOog20RATE() {
		return oog20RATE;
	}

	public void setOog20RATE(double oog20rate) {
		oog20RATE = oog20rate;
	}

	public double getOog40RATE() {
		return oog40RATE;
	}

	public void setOog40RATE(double oog40rate) {
		oog40RATE = oog40rate;
	}

	public double getRi20RATE() {
		return ri20RATE;
	}

	public void setRi20RATE(double ri20rate) {
		ri20RATE = ri20rate;
	}

	public double getRi40RATE() {
		return ri40RATE;
	}

	public void setRi40RATE(double ri40rate) {
		ri40RATE = ri40rate;
	}

	public double getImco_20RATE() {
		return imco_20RATE;
	}

	public void setImco_20RATE(double imco_20rate) {
		imco_20RATE = imco_20rate;
	}

	public double getImco_40RATE() {
		return imco_40RATE;
	}

	public void setImco_40RATE(double imco_40rate) {
		imco_40RATE = imco_40rate;
	}

	public double getRev() {
		return rev;
	}

	public void setRev(double rev) {
		this.rev = rev;
	}

	public String getCustomer() {
		return customer;
	}

	public void setCustomer(String customer) {
		this.customer = customer;
	}

	public String getCurrencyCode() {
		return currencyCode;
	}

	public void setCurrencyCode(String currencyCode) {
		this.currencyCode = currencyCode;
	}

	public String InvoiceNo;
	public String InvoiceDate;
	public String Company;
	public String CompanyCode;
	public String BlRelated;
	public String CustomerName;
	public String CustomerCode;
	public String MloCode;
	public String MloName;
	public String Subject;
	public String CurrencyName;

	public String ExchangeRate;
	public String Voyage;
	public String vesselcode;

	public String VesselName;
	public String ServiceCode;
	public String ServiceName;
	public int Unit20;
	public int Unit40;
	public String Pol;
	public String Pod;
	public String sailingDate;
	public String bl;
	private String baseCompany;
	private String payerAddress;
	public String payeraccountCode;

	public boolean isEdit;
	public String Port;
	public int PortSequence;
	public String AccountHeadName;
	public String AccountHeadCode;
	public List<StackInvoiceDetailBean> GIDtl;
	public double TotalBCamount;
	public double TotalTCamount;

	private String CustomerAddress;
	private String customerPhoneNo;
	private String customerFaxNo;
	private String customerEmail;
	private String CompanyAddress;
	private String CompanyPhoneNo;
	private String CompanyFaxNo;
	private String CompanyEmail;
	private String CompanyCurrency;

	private String totalBCAmountInWords;
	private String totalTCAmountInWords;

	public List vesselList;
	public List bLlist;
	public List customerList;
	public List mloList;
	public List voyageList;
	public List portList;

	public String id;
	public String text;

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

	public String getCompanyCode() {
		return CompanyCode;
	}

	public void setCompanyCode(String companyCode) {
		CompanyCode = companyCode;
	}

	public String getBlRelated() {
		return BlRelated;
	}

	public void setBlRelated(String blRelated) {
		BlRelated = blRelated;
	}

	public String getCustomerName() {
		return CustomerName;
	}

	public void setCustomerName(String customerName) {
		CustomerName = customerName;
	}

	public String getCustomerCode() {
		return CustomerCode;
	}

	public void setCustomerCode(String customerCode) {
		CustomerCode = customerCode;
	}

	public String getMloCode() {
		return MloCode;
	}

	public void setMloCode(String mloCode) {
		MloCode = mloCode;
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

	public String getCurrencyName() {
		return CurrencyName;
	}

	public void setCurrencyName(String currencyName) {
		CurrencyName = currencyName;
	}

	public String getExchangeRate() {
		return ExchangeRate;
	}

	public void setExchangeRate(String exchangeRate) {
		ExchangeRate = exchangeRate;
	}

	public String getVoyage() {
		return Voyage;
	}

	public void setVoyage(String voyage) {
		Voyage = voyage;
	}

	

	public String getVesselcode() {
		return vesselcode;
	}

	public void setVesselcode(String vesselcode) {
		this.vesselcode = vesselcode;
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

	public int getUnit20() {
		return Unit20;
	}

	public void setUnit20(int unit20) {
		Unit20 = unit20;
	}

	public int getUnit40() {
		return Unit40;
	}

	public void setUnit40(int unit40) {
		Unit40 = unit40;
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

	public boolean isEdit() {
		return isEdit;
	}

	public void setEdit(boolean isEdit) {
		this.isEdit = isEdit;
	}

	public String getPort() {
		return Port;
	}

	public void setPort(String port) {
		Port = port;
	}

	public int getPortSequence() {
		return PortSequence;
	}

	public void setPortSequence(int portSequence) {
		PortSequence = portSequence;
	}

	public String getAccountHeadName() {
		return AccountHeadName;
	}

	public void setAccountHeadName(String accountHeadName) {
		AccountHeadName = accountHeadName;
	}

	public String getAccountHeadCode() {
		return AccountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		AccountHeadCode = accountHeadCode;
	}

	public List getbLlist() {
		return bLlist;
	}

	public void setbLlist(List bLlist) {
		this.bLlist = bLlist;
	}

	public List getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List customerList) {
		this.customerList = customerList;
	}

	public List getMloList() {
		return mloList;
	}

	public void setMloList(List mloList) {
		this.mloList = mloList;
	}

	public List getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List voyageList) {
		this.voyageList = voyageList;
	}

	public List getPortList() {
		return portList;
	}

	public void setPortList(List portList) {
		this.portList = portList;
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

	public String getSailingDate() {
		return sailingDate;
	}

	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}

	public String getBl() {
		return bl;
	}

	public void setBl(String bl) {
		this.bl = bl;
	}

	public double getTotalBCamount() {
		return TotalBCamount;
	}

	public void setTotalBCamount(double totalBCamount) {
		TotalBCamount = totalBCamount;
	}

	public double getTotalTCamount() {
		return TotalTCamount;
	}

	public void setTotalTCamount(double totalTCamount) {
		TotalTCamount = totalTCamount;
	}

	public List getVesselList() {
		return vesselList;
	}

	public void setVesselList(List vesselList) {
		this.vesselList = vesselList;
	}

	public List<StackInvoiceDetailBean> getGIDtl() {
		return GIDtl;
	}

	public void setGIDtl(List<StackInvoiceDetailBean> gIDtl) {
		GIDtl = gIDtl;
	}

	public String getBaseCompany() {
		return baseCompany;
	}

	public void setBaseCompany(String baseCompany) {
		this.baseCompany = baseCompany;
	}

	public String getPayerAddress() {
		return payerAddress;
	}

	public void setPayerAddress(String payerAddress) {
		this.payerAddress = payerAddress;
	}

	public String getCustomerAddress() {
		return CustomerAddress;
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
		return CompanyAddress;
	}

	public String getCompanyPhoneNo() {
		return CompanyPhoneNo;
	}

	public String getCompanyFaxNo() {
		return CompanyFaxNo;
	}

	public String getCompanyEmail() {
		return CompanyEmail;
	}

	public void setCustomerAddress(String customerAddress) {
		CustomerAddress = customerAddress;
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
		CompanyAddress = companyAddress;
	}

	public void setCompanyPhoneNo(String companyPhoneNo) {
		CompanyPhoneNo = companyPhoneNo;
	}

	public void setCompanyFaxNo(String companyFaxNo) {
		CompanyFaxNo = companyFaxNo;
	}

	public void setCompanyEmail(String companyEmail) {
		CompanyEmail = companyEmail;
	}

	public String getCompanyCurrency() {
		return CompanyCurrency;
	}

	public void setCompanyCurrency(String companyCurrency) {
		CompanyCurrency = companyCurrency;
	}

	public String getTotalBCAmountInWords() {
		return totalBCAmountInWords;
	}

	public String getTotalTCAmountInWords() {
		return totalTCAmountInWords;
	}

	public void setTotalBCAmountInWords(String totalBCAmountInWords) {
		this.totalBCAmountInWords = totalBCAmountInWords;
	}

	public void setTotalTCAmountInWords(String totalTCAmountInWords) {
		this.totalTCAmountInWords = totalTCAmountInWords;
	}

	public String getPayeraccountCode() {
		return payeraccountCode;
	}

	public void setPayeraccountCode(String payeraccountCode) {
		this.payeraccountCode = payeraccountCode;
	}

	public String getBl_no() {
		return bl_no;
	}

	public void setBl_no(String bl_no) {
		this.bl_no = bl_no;
	}

	public String getExvoyage() {
		return exvoyage;
	}

	public void setExvoyage(String exvoyage) {
		this.exvoyage = exvoyage;
	}

	public double getR20RATE() {
		return r20RATE;
	}

	public void setR20RATE(double r20rate) {
		r20RATE = r20rate;
	}

	public double getR40RATE() {
		return r40RATE;
	}

	public void setR40RATE(double r40rate) {
		r40RATE = r40rate;
	}

	public String getPayername() {
		return payername;
	}

	public void setPayername(String payername) {
		this.payername = payername;
	}

	public String getCreditnotenumber() {
		return creditnotenumber;
	}

	public void setCreditnotenumber(String creditnotenumber) {
		this.creditnotenumber = creditnotenumber;
	}

	public String getReverseapproval() {
		return reverseapproval;
	}

	public void setReverseapproval(String reverseapproval) {
		this.reverseapproval = reverseapproval;
	}

	public String getStackActivityType() {
		return stackActivityType;
	}

	public void setStackActivityType(String stackActivityType) {
		this.stackActivityType = stackActivityType;
	}

	public String getCostActivityType() {
		return costActivityType;
	}

	public void setCostActivityType(String costActivityType) {
		this.costActivityType = costActivityType;
	}

	public int getTdlCount() {
		return tdlCount;
	}

	public void setTdlCount(int tdlCount) {
		this.tdlCount = tdlCount;
	}

	public int getStackCount() {
		return stackCount;
	}

	public void setStackCount(int stackCount) {
		this.stackCount = stackCount;
	}
	

}
