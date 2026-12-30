package com.feedertech.Schedulers;



import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Comparator;
import java.util.Date;
import java.util.List;

import com.feedertech.finance.invoice.phcinvoicenew.PHCInvoiceNewBean;

public class PHCInvoiceBean implements Comparator<PHCInvoiceBean> {

	private String loadingNo;
	private String blNo;
	private String vesselName;
	private String voyageId;
	private String sectorName;
	private String pol;
	private int polSeq;
	private String pod;
	private int podSeq;
	private String fpod;
	private String pot;
	private String customer;
	private String mloCode;
	private String sailingDate;
	private String flag;
	private String leg;
	private String originalbl;
	private String bookdtlid;
	private String shipment;
	private String service;
	private String slNo;
	private String remarks;
	private String payer;
	private int totMty;
	private int totCount;
	private int totDg;
	private boolean isAvailable;
	private int docBl;
	private String payment;
	private String podEta;
	private String billingTerms;
	private List<PHCInvoiceNewBean> quoteList;

	public String getLoadingNo() {
		return loadingNo;
	}
	public void setLoadingNo(String loadingNo) {
		this.loadingNo = loadingNo;
	}
	public String getBlNo() {
		return blNo;
	}
	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}
	public String getVesselName() {
		return vesselName;
	}
	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}
	public String getVoyageId() {
		return voyageId;
	}
	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}
	public String getSectorName() {
		return sectorName;
	}
	public void setSectorName(String sectorName) {
		this.sectorName = sectorName;
	}
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	public int getPolSeq() {
		return polSeq;
	}
	public void setPolSeq(int polSeq) {
		this.polSeq = polSeq;
	}
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	public int getPodSeq() {
		return podSeq;
	}
	public void setPodSeq(int podSeq) {
		this.podSeq = podSeq;
	}
	public String getFpod() {
		return fpod;
	}
	public void setFpod(String fpod) {
		this.fpod = fpod;
	}
	public String getPot() {
		return pot;
	}
	public void setPot(String pot) {
		this.pot = pot;
	}
	public String getCustomer() {
		return customer;
	}
	public void setCustomer(String customer) {
		this.customer = customer;
	}
	public String getMloCode() {
		return mloCode;
	}
	public void setMloCode(String mloCode) {
		this.mloCode = mloCode;
	}
	public String getSailingDate() {
		return sailingDate;
	}
	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}
	public String getFlag() {
		return flag;
	}
	public void setFlag(String flag) {
		this.flag = flag;
	}
	public String getLeg() {
		return leg;
	}
	public void setLeg(String leg) {
		this.leg = leg;
	}
	public String getOriginalbl() {
		return originalbl;
	}
	public void setOriginalbl(String originalbl) {
		this.originalbl = originalbl;
	}
	public String getBookdtlid() {
		return bookdtlid;
	}
	public void setBookdtlid(String bookdtlid) {
		this.bookdtlid = bookdtlid;
	}
	public String getShipment() {
		return shipment;
	}
	public void setShipment(String shipment) {
		this.shipment = shipment;
	}
	public String getService() {
		return service;
	}
	public void setService(String service) {
		this.service = service;
	}
	public String getSlNo() {
		return slNo;
	}
	public void setSlNo(String slNo) {
		this.slNo = slNo;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public String getPayer() {
		return payer;
	}
	public void setPayer(String payer) {
		this.payer = payer;
	}
	public int getTotMty() {
		return totMty;
	}
	public void setTotMty(int totMty) {
		this.totMty = totMty;
	}
	public boolean isAvailable() {
		return isAvailable;
	}
	public void setAvailable(boolean isAvailable) {
		this.isAvailable = isAvailable;
	}
	public int getTotCount() {
		return totCount;
	}
	public void setTotCount(int totCount) {
		this.totCount = totCount;
	}
	public int getDocBl() {
		return docBl;
	}
	public void setDocBl(int docBl) {
		this.docBl = docBl;
	}

	public int getTotDg() {
		return totDg;
	}
	public void setTotDg(int totDg) {
		this.totDg = totDg;
	}
	public String getPayment() {
		return payment;
	}
	public void setPayment(String payment) {
		this.payment = payment;
	}
	
	public String getPodEta() {
		return podEta;
	}
	public void setPodEta(String podEta) {
		this.podEta = podEta;
	}
	@Override
	public int compare(PHCInvoiceBean obj1, PHCInvoiceBean obj2) {

		SimpleDateFormat sdf =new SimpleDateFormat("dd/MM/yyyy");
		Date date1 =null,date2=null;
		try {
			 date1=sdf.parse(obj1.getSailingDate());
			 date2=sdf.parse(obj2.getSailingDate());
		} catch (ParseException e) {
			e.printStackTrace();
		}

		return date1.compareTo(date2);
	}
	public List<PHCInvoiceNewBean> getQuoteList() {
		return quoteList;
	}
	public void setQuoteList(List<PHCInvoiceNewBean> quoteList) {
		this.quoteList = quoteList;
	}
	public String getBillingTerms() {
		return billingTerms;
	}
	public void setBillingTerms(String billingTerms) {
		this.billingTerms = billingTerms;
	}

}
