package com.feedertech.operations.opsreports.CompetitorPerformance;

import java.io.Serializable;
import java.util.ArrayList;

import com.feedertech.common.auditlog.AuditLoggable;
import com.feedertech.common.auditlog.AuditLoggableType;

@AuditLoggableType(tableName = "Competitor Perf.", formCode = "F0094")
public class CompetitorPerformanceBean implements Serializable {

	String mloName;
	String pol;
	String pod;
	private String mmrFpod;
	String mmrMonth;
	String mmrYear;
	private String mmrSector;
	int etyCumulative;
	int ldnCumulative;
	int totalCumulative;
	String mmrId;
	String title;
	String totalJv;
	String nonJv;
	String ssfShare;
	String jvShare;
	int fullTotal;
	String mnthYears;
	String mlo;
	String slot;
	int total;
	String year1;
	String voyage;
	int twentys;
	String fromMonth;
	String toMonth;
	String fromYear;
	String toYear;
	String separateReport;
	String dtlPol;
	String dtlTwenty;
	String dtlForty;
	
	int teus;
	double weight;

	private ArrayList SlotMMRList = new ArrayList();
	private ArrayList rowList = new ArrayList();
	ArrayList<CompetitorPerformanceBeanDtl> dtlList;

	
	@AuditLoggable(fieldName = "TEUS", displayName = "Teus")
	public int getTeus() {
		return teus;
	}

	public void setTeus(int teus) {
		this.teus = teus;
	}

	public double getWeight() {
		return weight;
	}

	public void setWeight(double weight) {
		this.weight = weight;
	}

	public String getDtlTwenty() {
		return dtlTwenty;
	}

	public void setDtlTwenty(String dtlTwenty) {
		this.dtlTwenty = dtlTwenty;
	}

	public String getDtlForty() {
		return dtlForty;
	}

	public void setDtlForty(String dtlForty) {
		this.dtlForty = dtlForty;
	}

	public String getDtlPol() {
		return dtlPol;
	}

	public void setDtlPol(String dtlPol) {
		this.dtlPol = dtlPol;
	}

	public String getSeparateReport() {
		return separateReport;
	}

	public void setSeparateReport(String separateReport) {
		this.separateReport = separateReport;
	}

	@AuditLoggable(fieldName = "Year", displayName = "Year")
	public String getYear1() {
		return year1;
	}

	public void setYear1(String year1) {
		this.year1 = year1;
	}

	@AuditLoggable(fieldName = "Voyage", displayName = "voyage")
	public String getVoyage() {
		return voyage;
	}

	public void setVoyage(String voyage) {
		this.voyage = voyage;
	}

	@AuditLoggable(fieldName = "Twenty", displayName = "Twenty")
	public int getTwentys() {
		return twentys;
	}

	public void setTwentys(int twentys) {
		this.twentys = twentys;
	}

	public ArrayList getRowList() {
		return rowList;
	}

	public void setRowList(ArrayList rowList) {
		this.rowList = rowList;
	}

	public ArrayList getSlotMMRList() {
		return SlotMMRList;
	}

	public void setSlotMMRList(ArrayList slotMMRList) {
		SlotMMRList = slotMMRList;
	}

	@AuditLoggable(fieldName = "Total", displayName = "Total")
	public int getTotal() {
		return total;
	}

	public void setTotal(int total) {
		this.total = total;
	}

	@AuditLoggable(fieldName = "Slot", displayName = "Slot")
	public String getSlot() {
		return slot;
	}

	public void setSlot(String slot) {
		this.slot = slot;
	}

	@AuditLoggable(fieldName = "MLO", displayName = "MLO")
	public String getMlo() {
		return mlo;
	}

	public void setMlo(String mlo) {
		this.mlo = mlo;
	}

	public String getMnthYears() {
		return mnthYears;
	}

	public void setMnthYears(String mnthYears) {
		this.mnthYears = mnthYears;
	}

	public ArrayList<CompetitorPerformanceBeanDtl> getDtlList() {
		return dtlList;
	}

	public void setDtlList(ArrayList<CompetitorPerformanceBeanDtl> dtlList) {
		this.dtlList = dtlList;
	}

	public String getMloName() {
		return mloName;
	}

	public void setMloName(String mloName) {
		this.mloName = mloName;
	}

	@AuditLoggable(fieldName = "Pol", displayName = "Pol")
	public String getPol() {
		return pol;
	}

	public void setPol(String pol) {
		this.pol = pol;
	}

	@AuditLoggable(fieldName = "Pod", displayName = "Pod")
	public String getPod() {
		return pod;
	}

	public void setPod(String pod) {
		this.pod = pod;
	}

	@AuditLoggable(fieldName = "Month", displayName = "Month")
	public String getMmrMonth() {
		return mmrMonth;
	}

	public void setMmrMonth(String mmrMonth) {
		this.mmrMonth = mmrMonth;
	}

	@AuditLoggable(fieldName = "Year", displayName = "Year")
	public String getMmrYear() {
		return mmrYear;
	}

	public void setMmrYear(String mmrYear) {
		this.mmrYear = mmrYear;
	}

	public String getMmrId() {
		return mmrId;
	}

	public void setMmrId(String mmrId) {
		this.mmrId = mmrId;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	@AuditLoggable(fieldName = "TotalJV", displayName = "TotalJV")
	public String getTotalJv() {
		return totalJv;
	}

	public void setTotalJv(String totalJv) {
		this.totalJv = totalJv;
	}

	@AuditLoggable(fieldName = "NonJV", displayName = "NonJV")
	public String getNonJv() {
		return nonJv;
	}

	public void setNonJv(String nonJv) {
		this.nonJv = nonJv;
	}

	@AuditLoggable(fieldName = "SSFShare", displayName = "SSFShare")
	public String getSsfShare() {
		return ssfShare;
	}

	public void setSsfShare(String ssfShare) {
		this.ssfShare = ssfShare;
	}

	@AuditLoggable(fieldName = "SSFShare", displayName = "SSFShare")
	public String getJvShare() {
		return jvShare;
	}

	public void setJvShare(String jvShare) {
		this.jvShare = jvShare;
	}

	@AuditLoggable(fieldName = "MTYcumulative", displayName = "MTYcumulative")
	public int getEtyCumulative() {
		return etyCumulative;
	}

	public void setEtyCumulative(int etyCumulative) {
		this.etyCumulative = etyCumulative;
	}

	@AuditLoggable(fieldName = "LDNcumulative", displayName = "LDNcumulative")
	public int getLdnCumulative() {
		return ldnCumulative;
	}

	public void setLdnCumulative(int ldnCumulative) {
		this.ldnCumulative = ldnCumulative;
	}

	@AuditLoggable(fieldName = "Totalcumulative", displayName = "Totalcumulative")
	public int getTotalCumulative() {
		return totalCumulative;
	}

	public void setTotalCumulative(int totalCumulative) {
		this.totalCumulative = totalCumulative;
	}

	public int getFullTotal() {
		return fullTotal;
	}

	public void setFullTotal(int fullTotal) {
		this.fullTotal = fullTotal;
	}

	public String getFromMonth() {
		return fromMonth;
	}

	public void setFromMonth(String fromMonth) {
		this.fromMonth = fromMonth;
	}

	public String getToMonth() {
		return toMonth;
	}

	public void setToMonth(String toMonth) {
		this.toMonth = toMonth;
	}

	public String getFromYear() {
		return fromYear;
	}

	public void setFromYear(String fromYear) {
		this.fromYear = fromYear;
	}

	public String getToYear() {
		return toYear;
	}

	public void setToYear(String toYear) {
		this.toYear = toYear;
	}

	@AuditLoggable(fieldName = "MMRSector", displayName = "MMRSector")
	public String getMmrSector() {
		return mmrSector;
	}

	public void setMmrSector(String mmrSector) {
		this.mmrSector = mmrSector;
	}

	@AuditLoggable(fieldName = "MMRFpod", displayName = "MMRFpod")
	public String getMmrFpod() {
		return mmrFpod;
	}

	public void setMmrFpod(String mmrFpod) {
		this.mmrFpod = mmrFpod;
	}

}
