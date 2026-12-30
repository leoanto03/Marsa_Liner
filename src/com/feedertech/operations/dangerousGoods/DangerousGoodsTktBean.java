package com.feedertech.operations.dangerousGoods;

public class DangerousGoodsTktBean {
	
	private String fromMailId;
	private String toMailId;
	private String subject;
	private String receivedDate;
 	private String mailContent;
 	private String openDt;
 	private String closeDt;
 	private String dgTktNo;
 	private String status;
 	private String tat;
 	private Integer tattime;
 	private Integer hours;
  	private Integer mins;
 	private Integer days;

 	private String openBy;
  	private String closeBy;
  	private String fromDate;
  	private String toDate;
  	private String conversationID;
  	private String internetMsgId;
  	private String year;
  	private String month;
  	private String statsCount;
  	private String followupRemarks;


  	private String approved_by;
  	private String approved_date;
  	private String approved_remarks;
  	private String rejected_by;
  	private String rejected_date;
  	private String rejected_remarks;
  	private String follow_by;
  	private String follow_date;
  	private String follow_remarks;
  	
  	//Pending Owners Approval ( for Special cases which send to Commercial Team )
  	private String poaby;
  	private String poadt;
  	private String poarem;
  	
  //Owners Approval Received ( for Special cases which send to Commercial Team )  	
  	private String oarby;
  	private String oardt;
  	private String oarrem;
  	
  	
  	

 	public String getPoaby() {
		return poaby;
	}
	public void setPoaby(String poaby) {
		this.poaby = poaby;
	}
	public String getPoadt() {
		return poadt;
	}
	public void setPoadt(String poadt) {
		this.poadt = poadt;
	}
	public String getPoarem() {
		return poarem;
	}
	public void setPoarem(String poarem) {
		this.poarem = poarem;
	}
	public String getOarby() {
		return oarby;
	}
	public void setOarby(String oarby) {
		this.oarby = oarby;
	}
	public String getOardt() {
		return oardt;
	}
	public void setOardt(String oardt) {
		this.oardt = oardt;
	}
	public String getOarrem() {
		return oarrem;
	}
	public void setOarrem(String oarrem) {
		this.oarrem = oarrem;
	}
	public String getFromMailId() {
		return fromMailId;
	}
	public void setFromMailId(String fromMailId) {
		this.fromMailId = fromMailId;
	}
	public String getToMailId() {
		return toMailId;
	}
	public void setToMailId(String toMailId) {
		this.toMailId = toMailId;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getReceivedDate() {
		return receivedDate;
	}
	public void setReceivedDate(String receivedDate) {
		this.receivedDate = receivedDate;
	}
	public String getMailContent() {
		return mailContent;
	}
	public void setMailContent(String mailContent) {
		this.mailContent = mailContent;
	}
	public String getOpenDt() {
		return openDt;
	}
	public void setOpenDt(String openDt) {
		this.openDt = openDt;
	}
	public String getCloseDt() {
		return closeDt;
	}
	public void setCloseDt(String closeDt) {
		this.closeDt = closeDt;
	}
	public String getDgTktNo() {
		return dgTktNo;
	}
	public void setDgTktNo(String dgTktNo) {
		this.dgTktNo = dgTktNo;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public String getTat() {
		return tat;
	}
	public void setTat(String tat) {
		this.tat = tat;
	}
	public String getOpenBy() {
		return openBy;
	}
	public void setOpenBy(String openBy) {
		this.openBy = openBy;
	}
	public String getCloseBy() {
		return closeBy;
	}
	public void setCloseBy(String closeBy) {
		this.closeBy = closeBy;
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
	public String getConversationID() {
		return conversationID;
	}
	public void setConversationID(String conversationID) {
		this.conversationID = conversationID;
	}
	public String getInternetMsgId() {
		return internetMsgId;
	}
	public void setInternetMsgId(String internetMsgId) {
		this.internetMsgId = internetMsgId;
	}
	public String getApproved_by() {
		return approved_by;
	}
	public void setApproved_by(String approved_by) {
		this.approved_by = approved_by;
	}
	public String getApproved_date() {
		return approved_date;
	}
	public void setApproved_date(String approved_date) {
		this.approved_date = approved_date;
	}
	public String getApproved_remarks() {
		return approved_remarks;
	}
	public void setApproved_remarks(String approved_remarks) {
		this.approved_remarks = approved_remarks;
	}
	public String getRejected_by() {
		return rejected_by;
	}
	public void setRejected_by(String rejected_by) {
		this.rejected_by = rejected_by;
	}
	public String getRejected_date() {
		return rejected_date;
	}
	public void setRejected_date(String rejected_date) {
		this.rejected_date = rejected_date;
	}
	public String getRejected_remarks() {
		return rejected_remarks;
	}
	public void setRejected_remarks(String rejected_remarks) {
		this.rejected_remarks = rejected_remarks;
	}
	public String getFollow_by() {
		return follow_by;
	}
	public void setFollow_by(String follow_by) {
		this.follow_by = follow_by;
	}
	public String getFollow_date() {
		return follow_date;
	}
	public void setFollow_date(String follow_date) {
		this.follow_date = follow_date;
	}
	public String getFollow_remarks() {
		return follow_remarks;
	}
	public void setFollow_remarks(String follow_remarks) {
		this.follow_remarks = follow_remarks;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getStatsCount() {
		return statsCount;
	}
	public void setStatsCount(String statsCount) {
		this.statsCount = statsCount;
	}
	public String getFollowupRemarks() {
		return followupRemarks;
	}
	public void setFollowupRemarks(String followupRemarks) {
		this.followupRemarks = followupRemarks;
	}
	public Integer getTattime() {
		return tattime;
	}
	public void setTattime(Integer tattime) {
		this.tattime = tattime;
	}
	public Integer getHours() {
		return hours;
	}
	public void setHours(Integer hours) {
		this.hours = hours;
	}
	public Integer getMins() {
		return mins;
	}
	public void setMins(Integer mins) {
		this.mins = mins;
	}
	public Integer getDays() {
		return days;
	}
	public void setDays(Integer days) {
		this.days = days;
	}
	 
}
