package com.feedertech.master.InvoiceAuditReport;
public class InvoiceAuditReportBean{
	
	private String auditInfo;
	private String vessel;
	private String voyage;
	private String fromdate;
	private String todate;
	private String sailingDt;
	private String blNo;
	private String loadingid;
	private String invoiceNo;
	private String invoiceDt;
	private String customerName;
	private String payerName;
	private String pol;
	private String pod;

	private String totalAmount;
	private String totalTeus;
	private String createdBy;
	private String createdDt;
	
	private Integer r20;
	private Integer r40;
	private Integer ri20;
	private Integer ri40;	
	private Integer oog20;
	private Integer oog40;
	private Integer oogsl;
	private Integer di20;
	private Integer di40;
	private Integer mi20;
	private Integer mi40;
	private Integer imco20;
	private Integer imco40;
	//Invoiced
	private Integer ioog20;
	private Integer ioog40;	
	private Integer ir20;
	private Integer ir40;
	private Integer iri20;
	private Integer iri40;	
	private Integer id20;
	private Integer id40;
	//Extra Columns
	private Integer refer_r40;
	private Integer refer_ri20;
	private Integer  refer_ri40;
	private Integer  oog_oog20;
	private Integer  oog_oog40;
	private Integer  imco_ri20;
	private Integer  imco_ri40;
	private Integer  gear_oog20;
	 private Integer  gear_oog40;
	 private Integer  imcothc_ri20;
	 private Integer  imcothc_ri40;
	 private Integer  oogthc_oog20;
	 private Integer  oogthc_oog40 ;
	 private Integer  referthc_r20;
	 private Integer  referthc_r40;
	 private Integer   referthc_ri20;
     private Integer  referthc_ri40;
     private Integer referimco_ri20;
     private Integer referimco_ri40;
     public Integer getReferimco_ri20() {
		return referimco_ri20;
	}
	public void setReferimco_ri20(Integer referimco_ri20) {
		this.referimco_ri20 = referimco_ri20;
	}
	public Integer getReferimco_ri40() {
		return referimco_ri40;
	}
	public void setReferimco_ri40(Integer referimco_ri40) {
		this.referimco_ri40 = referimco_ri40;
	}
	public Integer getReferthc_other() {
		return referthc_other;
	}
	public void setReferthc_other(Integer referthc_other) {
		this.referthc_other = referthc_other;
	}
	public Integer getGear_other() {
		return gear_other;
	}
	public void setGear_other(Integer gear_other) {
		this.gear_other = gear_other;
	}
	public Integer getImcothc_other() {
		return imcothc_other;
	}
	public void setImcothc_other(Integer imcothc_other) {
		this.imcothc_other = imcothc_other;
	}
	public Integer getOogthc_other() {
		return oogthc_other;
	}
	public void setOogthc_other(Integer oogthc_other) {
		this.oogthc_other = oogthc_other;
	}
	private Integer referthc_other;
     private Integer gear_other;
     private Integer imcothc_other;
     private Integer oogthc_other;
	
	private Integer refer_r20;
	public Integer getRefer_r20() {
		return refer_r20;
	}
	public void setRefer_r20(Integer refer_r20) {
		this.refer_r20 = refer_r20;
	}
	public Integer getRefer_r40() {
		return refer_r40;
	}
	public void setRefer_r40(Integer refer_r40) {
		this.refer_r40 = refer_r40;
	}
	public Integer getRefer_ri20() {
		return refer_ri20;
	}
	public void setRefer_ri20(Integer refer_ri20) {
		this.refer_ri20 = refer_ri20;
	}
	public Integer getRefer_ri40() {
		return refer_ri40;
	}
	public void setRefer_ri40(Integer refer_ri40) {
		this.refer_ri40 = refer_ri40;
	}
	public Integer getOog_oog20() {
		return oog_oog20;
	}
	public void setOog_oog20(Integer oog_oog20) {
		this.oog_oog20 = oog_oog20;
	}
	public Integer getOog_oog40() {
		return oog_oog40;
	}
	public void setOog_oog40(Integer oog_oog40) {
		this.oog_oog40 = oog_oog40;
	}
	public Integer getImco_ri20() {
		return imco_ri20;
	}
	public void setImco_ri20(Integer imco_ri20) {
		this.imco_ri20 = imco_ri20;
	}
	public Integer getImco_ri40() {
		return imco_ri40;
	}
	public void setImco_ri40(Integer imco_ri40) {
		this.imco_ri40 = imco_ri40;
	}
	public Integer getGear_oog20() {
		return gear_oog20;
	}
	public void setGear_oog20(Integer gear_oog20) {
		this.gear_oog20 = gear_oog20;
	}
	public Integer getGear_oog40() {
		return gear_oog40;
	}
	public void setGear_oog40(Integer gear_oog40) {
		this.gear_oog40 = gear_oog40;
	}
	public Integer getImcothc_ri20() {
		return imcothc_ri20;
	}
	public void setImcothc_ri20(Integer imcothc_ri20) {
		this.imcothc_ri20 = imcothc_ri20;
	}
	public Integer getImcothc_ri40() {
		return imcothc_ri40;
	}
	public void setImcothc_ri40(Integer imcothc_ri40) {
		this.imcothc_ri40 = imcothc_ri40;
	}
	public Integer getOogthc_oog20() {
		return oogthc_oog20;
	}
	public void setOogthc_oog20(Integer oogthc_oog20) {
		this.oogthc_oog20 = oogthc_oog20;
	}
	public Integer getOogthc_oog40() {
		return oogthc_oog40;
	}
	public void setOogthc_oog40(Integer oogthc_oog40) {
		this.oogthc_oog40 = oogthc_oog40;
	}
	public Integer getReferthc_r20() {
		return referthc_r20;
	}
	public void setReferthc_r20(Integer referthc_r20) {
		this.referthc_r20 = referthc_r20;
	}
	public Integer getReferthc_r40() {
		return referthc_r40;
	}
	public void setReferthc_r40(Integer referthc_r40) {
		this.referthc_r40 = referthc_r40;
	}
	public Integer getReferthc_ri20() {
		return referthc_ri20;
	}
	public void setReferthc_ri20(Integer referthc_ri20) {
		this.referthc_ri20 = referthc_ri20;
	}
	public Integer getReferthc_ri40() {
		return referthc_ri40;
	}
	public void setReferthc_ri40(Integer referthc_ri40) {
		this.referthc_ri40 = referthc_ri40;
	}

	public String getLoadingid() {
		return loadingid;
	}
	public void setLoadingid(String loadingid) {
		this.loadingid = loadingid;
	}
	public Integer getR20() {
		return r20;
	}
	public void setR20(Integer r20) {
		this.r20 = r20;
	}
	public Integer getR40() {
		return r40;
	}
	public void setR40(Integer r40) {
		this.r40 = r40;
	}
	public Integer getRi20() {
		return ri20;
	}
	public void setRi20(Integer ri20) {
		this.ri20 = ri20;
	}
	public Integer getRi40() {
		return ri40;
	}
	public void setRi40(Integer ri40) {
		this.ri40 = ri40;
	}
	public Integer getIr20() {
		return ir20;
	}
	public void setIr20(Integer ir20) {
		this.ir20 = ir20;
	}
	public Integer getIr40() {
		return ir40;
	}
	public void setIr40(Integer ir40) {
		this.ir40 = ir40;
	}
	public Integer getIri20() {
		return iri20;
	}
	public void setIri20(Integer iri20) {
		this.iri20 = iri20;
	}
	public Integer getIri40() {
		return iri40;
	}
	public void setIri40(Integer iri40) {
		this.iri40 = iri40;
	}
	public Integer getOog20() {
		return oog20;
	}
	public void setOog20(Integer oog20) {
		this.oog20 = oog20;
	}
	public Integer getOog40() {
		return oog40;
	}
	public void setOog40(Integer oog40) {
		this.oog40 = oog40;
	}
	public Integer getOogsl() {
		return oogsl;
	}
	public void setOogsl(Integer oogsl) {
		this.oogsl = oogsl;
	}
	public Integer getIoog20() {
		return ioog20;
	}
	public void setIoog20(Integer ioog20) {
		this.ioog20 = ioog20;
	}
	public Integer getIoog40() {
		return ioog40;
	}
	public void setIoog40(Integer ioog40) {
		this.ioog40 = ioog40;
	}
	public Integer getDi20() {
		return di20;
	}
	public void setDi20(Integer di20) {
		this.di20 = di20;
	}
	public Integer getDi40() {
		return di40;
	}
	public void setDi40(Integer di40) {
		this.di40 = di40;
	}
	public Integer getMi20() {
		return mi20;
	}
	public void setMi20(Integer mi20) {
		this.mi20 = mi20;
	}
	public Integer getMi40() {
		return mi40;
	}
	public void setMi40(Integer mi40) {
		this.mi40 = mi40;
	}
	public Integer getImco20() {
		return imco20;
	}
	public void setImco20(Integer imco20) {
		this.imco20 = imco20;
	}
	public Integer getImco40() {
		return imco40;
	}
	public void setImco40(Integer imco40) {
		this.imco40 = imco40;
	}
	public Integer getId20() {
		return id20;
	}
	public void setId20(Integer id20) {
		this.id20 = id20;
	}
	public Integer getId40() {
		return id40;
	}
	public void setId40(Integer id40) {
		this.id40 = id40;
	}

	
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	public String getVoyage() {
		return voyage;
	}
	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}
	public String getFromdate() {
		return fromdate;
	}
	public void setFromdate(String fromdate) {
		this.fromdate = fromdate;
	}
	public String getTodate() {
		return todate;
	}
	public void setTodate(String todate) {
		this.todate = todate;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getInvoiceDt() {
		return invoiceDt;
	}
	public void setInvoiceDt(String invoiceDt) {
		this.invoiceDt = invoiceDt;
	}
	
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}
	public String getPayerName() {
		return payerName;
	}
	public void setPayerName(String payerName) {
		this.payerName = payerName;
	}
	public String getPol() {
		return pol;
	}
	public void setPol(String pol) {
		this.pol = pol;
	}
	public String getPod() {
		return pod;
	}
	public void setPod(String pod) {
		this.pod = pod;
	}
	public String getTotalAmount() {
		return totalAmount;
	}
	public void setTotalAmount(String totalAmount) {
		this.totalAmount = totalAmount;
	}
	public String getTotalTeus() {
		return totalTeus;
	}
	public void setTotalTeus(String totalTeus) {
		this.totalTeus = totalTeus;
	}
	public String getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(String createdBy) {
		this.createdBy = createdBy;
	}
	public String getCreatedDt() {
		return createdDt;
	}
	public void setCreatedDt(String createdDt) {
		this.createdDt = createdDt;
	}
	public String getBlNo() {
		return blNo;
	}
	public void setBlNo(String blNo) {
		this.blNo = blNo;
	}
	
	public String getSailingDt() {
		return sailingDt;
	}
	public void setSailingDt(String sailingDt) {
		this.sailingDt = sailingDt;
	}
	public String getAuditInfo() {
		return auditInfo;
	}
	public void setAuditInfo(String auditInfo) {
		this.auditInfo = auditInfo;
	}
	
	
	
}
