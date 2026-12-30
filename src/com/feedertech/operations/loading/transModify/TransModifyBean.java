package com.feedertech.operations.loading.transModify;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "TransModify", formCode = "F3458")
public class TransModifyBean {

	private String id;
	private String text;
	private String bookingRequestNo;
	private String bookingDetailId;
	private String transDetailId;
	private String vesselId;
	private String voyageNo;
	private String pol;
	private String pod;
	private String fpod;
	private String mloname;
	private String totalteus;
	private String polseq;
	private String podseq;
	private String mlo;
	private String exvoyage;
	private String flag;
	private String port;
	private String year;
	private double yearlybudget;
	private double monthlybudget;
	private String fromDate;
	private String toDate;
	
	public double getYearlybudget() {
		return yearlybudget;
	}

	public void setYearlybudget(double yearlybudget) {
		this.yearlybudget = yearlybudget;
	}

	public double getMonthlybudget() {
		return monthlybudget;
	}

	public void setMonthlybudget(double monthlybudget) {
		this.monthlybudget = monthlybudget;
	}

	@AuditLoggable(fieldName = "ID", displayName = "ID")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@AuditLoggable(fieldName = "TEXT", displayName = "TEXT")
	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}
	@AuditLoggable(fieldName = "BOOKINGREQNO", displayName = "BOOKINGREQNO")
	public String getBookingRequestNo() {
		return bookingRequestNo;
	}

	public void setBookingRequestNo(String bookingRequestNo) {
		this.bookingRequestNo = bookingRequestNo;
	}

	@AuditLoggable(fieldName = "BOOKDETAIL", displayName = "BOOKDETAIL")
	public String getBookingDetailId() {
		return bookingDetailId;
	}

	public void setBookingDetailId(String bookingDetailId) {
		this.bookingDetailId = bookingDetailId;
	}
	@AuditLoggable(fieldName = "TRANSDETAIL", displayName = "TRANSDETAIL")
	public String getTransDetailId() {
		return transDetailId;
	}

	public void setTransDetailId(String transDetailId) {
		this.transDetailId = transDetailId;
	}
	@AuditLoggable(fieldName = "VESSELID", displayName = "VESSELID")
	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}
	@AuditLoggable(fieldName = "VOYAGENO", displayName = "VOYAGENO")
	public String getVoyageNo() {
		return voyageNo;
	}

	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}
	@AuditLoggable(fieldName = "POL", displayName = "POL")
	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}
	@AuditLoggable(fieldName = "POD", displayName = "POD")
	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}
	@AuditLoggable(fieldName = "FPOD", displayName = "FPOD")
	public String getFpod() {
		return fpod;
	}

	public void setFpod(String fpod) {
		this.fpod = fpod;
	}

	@AuditLoggable(fieldName = "MLONAME", displayName = "MLONAME")
	public String getMloname() {
		return mloname;
	}

	public void setMloname(String mloname) {
		this.mloname = mloname;
	}
	@AuditLoggable(fieldName = "TOTAL TEUS", displayName = "TOTAL TEUS")
	public String getTotalteus() {
		return totalteus;
	}
	
	public void setTotalteus(String totalteus) {
		this.totalteus = totalteus;
	}
	@AuditLoggable(fieldName = "POLSEQ", displayName = "POLSEQ")
	public String getPolseq() {
		return polseq;
	}

	public void setPolseq(String polseq) {
		this.polseq = polseq;
	}
	@AuditLoggable(fieldName = "PODSEQ", displayName = "PODSEQ")
	public String getPodseq() {
		return podseq;
	}

	public void setPodseq(String podseq) {
		this.podseq = podseq;
	}
	@AuditLoggable(fieldName = "MLO", displayName = "MLO")
	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}
	@AuditLoggable(fieldName = "EXVOYAGE", displayName = "EXVOYAGE")
	public String getExvoyage() {
		return exvoyage;
	}

	public void setExvoyage(String exvoyage) {
		this.exvoyage = exvoyage;
	}
	@AuditLoggable(fieldName = "FLAG", displayName = "FLAG")
	public String getFlag() {
		return flag;
	}

	public void setFlag(String flag) {
		this.flag = flag;
	}
	@AuditLoggable(fieldName = "PORT", displayName = "PORT")
	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}
	@AuditLoggable(fieldName = "YEAR", displayName = "YEAR")
	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

}
