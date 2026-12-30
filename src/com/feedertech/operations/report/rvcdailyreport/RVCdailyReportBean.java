package com.feedertech.operations.report.rvcdailyreport;

public class RVCdailyReportBean {
	
	public String id;
	public String text;
	public String companyCode;
	public String week;
	public String fromDate;
	public String toDate;
	public String selectedDate;
	public String year;
	public String VOYAGE_ID;
	
	
	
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
	public String getCompanyCode() {
		return companyCode;
	}
	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}
	public String getWeek() {
		return week;
	}
	public void setWeek(String week) {
		this.week = week;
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
	public String getSelectedDate() {
		return selectedDate;
	}
	public void setSelectedDate(String selectedDate) {
		this.selectedDate = selectedDate;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getVOYAGE_ID() {
		return VOYAGE_ID;
	}
	public void setVOYAGE_ID(String vOYAGE_ID) {
		VOYAGE_ID = vOYAGE_ID;
	}

	public String service;
	public String vesselname;
	public String completion;
	public String CompletedPort;
	public String pic;
	public String review;
	public String hod;
	public String voyageclosed;
	public String finalreview;
	public String circulated;
	public String delay;
	public String reasodelay;
	double rvproforma = 0.0;
	double rvactual = 0.0;
	public String reasonrvdays;

	public String getService() {
		return service;
	}
	public void setService(String service) {
		this.service = service;
	}
	public String getVesselname() {
		return vesselname;
	}
	public void setVesselname(String vesselname) {
		this.vesselname = vesselname;
	}
	public String getCompletion() {
		return completion;
	}
	public void setCompletion(String completion) {
		this.completion = completion;
	}
	public String getCompletedPort() {
		return CompletedPort;
	}
	public void setCompletedPort(String completedPort) {
		CompletedPort = completedPort;
	}
	public String getPic() {
		return pic;
	}
	public void setPic(String pic) {
		this.pic = pic;
	}
	public String getReview() {
		return review;
	}
	public void setReview(String review) {
		this.review = review;
	}
	public String getHod() {
		return hod;
	}
	public void setHod(String hod) {
		this.hod = hod;
	}
	public String getVoyageclosed() {
		return voyageclosed;
	}
	public void setVoyageclosed(String voyageclosed) {
		this.voyageclosed = voyageclosed;
	}
	public String getFinalreview() {
		return finalreview;
	}
	public void setFinalreview(String finalreview) {
		this.finalreview = finalreview;
	}
	public String getCirculated() {
		return circulated;
	}
	public void setCirculated(String circulated) {
		this.circulated = circulated;
	}
	public String getDelay() {
		return delay;
	}
	public void setDelay(String delay) {
		this.delay = delay;
	}
	public String getReasodelay() {
		return reasodelay;
	}
	public void setReasodelay(String reasodelay) {
		this.reasodelay = reasodelay;
	}
	public double getRvproforma() {
		return rvproforma;
	}
	public void setRvproforma(double rvproforma) {
		this.rvproforma = rvproforma;
	}
	public double getRvactual() {
		return rvactual;
	}
	public void setRvactual(double rvactual) {
		this.rvactual = rvactual;
	}
	public String getReasonrvdays() {
		return reasonrvdays;
	}
	public void setReasonrvdays(String reasonrvdays) {
		this.reasonrvdays = reasonrvdays;
	}
	
}
