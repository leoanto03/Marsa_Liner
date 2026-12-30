package com.feedertech.finance.reports.expense.costCompletion;

import java.util.List;

public class CostCompletionBean {

	private String vesselId;
	private String voyageId;
	private String vesselCode;
	private String voyageCode;
	private String saildate;
	private String week;
	private String year;
	private String port;
	private String accountHead;
	private String rotation;
	private Double provision;
	private Double credit;
	private Double debit;
	private String method;
	private String month;
	private String accountHeadName;
	private String remarks;
	private String jvDate;
	private int rowindex;
	private List<CostCompletionBean> detailList;
	private List<CostCompletionBean> subdetailList;
	private String ahcode;
	private boolean isSubListStatus;
	private String pseq;
	private String chargetype;
	private double bcamount;
	private String voyhide;
	private boolean includeHideVoy;
	private String hidevoy;
	private boolean check;
	private List<CostCompletionBean> breakUpList;
	private String vessel;
	private String sector;
	private String journalno;
	private String description;
	private String oppAcctHead;
	private String oppAcctHead1;
	private String company;
	private String oppAcctName;
	private String narration;
	private String draftjv;
	private String Id;
	private String text;
	private List<CostCompletionBean> oppAcctHeadList;

	

	public List<CostCompletionBean> getOppAcctHeadList() {
		return oppAcctHeadList;
	}

	public void setOppAcctHeadList(List<CostCompletionBean> oppAcctHeadList) {
		this.oppAcctHeadList = oppAcctHeadList;
	}

	public String getId() {
		return Id;
	}

	public void setId(String id) {
		Id = id;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public String getDraftjv() {
		return draftjv;
	}

	public void setDraftjv(String draftjv) {
		this.draftjv = draftjv;
	}

	public String getNarration() {
		return narration;
	}

	public void setNarration(String narration) {
		this.narration = narration;
	}

	public String getOppAcctName() {
		return oppAcctName;
	}

	public void setOppAcctName(String oppAcctName) {
		this.oppAcctName = oppAcctName;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}
	
	public String getOppAcctHead() {
		return oppAcctHead;
	}

	public void setOppAcctHead(String oppAcctHead) {
		this.oppAcctHead = oppAcctHead;
	}

	public String getJournalno() {
		return journalno;
	}

	public void setJournalno(String journalno) {
		this.journalno = journalno;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getVessel() {
		return vessel;
	}

	public void setVessel(String vessel) {
		this.vessel = vessel;
	}

	public String getSector() {
		return sector;
	}

	public void setSector(String sector) {
		this.sector = sector;
	}

	public List<CostCompletionBean> getBreakUpList() {
		return breakUpList;
	}

	public void setBreakUpList(List<CostCompletionBean> breakUpList) {
		this.breakUpList = breakUpList;
	}

	public boolean isCheck() {
		return check;
	}

	public void setCheck(boolean check) {
		this.check = check;
	}

	public boolean isIncludeHideVoy() {
		return includeHideVoy;
	}

	public void setIncludeHideVoy(boolean includeHideVoy) {
		this.includeHideVoy = includeHideVoy;
	}

	public String getHidevoy() {
		return hidevoy;
	}

	public void setHidevoy(String hidevoy) {
		this.hidevoy = hidevoy;
	}

	public String getVoyhide() {
		return voyhide;
	}

	public void setVoyhide(String voyhide) {
		this.voyhide = voyhide;
	}

	public String getPseq() {
		return pseq;
	}

	public void setPseq(String pseq) {
		this.pseq = pseq;
	}

	public String getChargetype() {
		return chargetype;
	}

	public void setChargetype(String chargetype) {
		this.chargetype = chargetype;
	}

	public double getBcamount() {
		return bcamount;
	}

	public void setBcamount(double bcamount) {
		this.bcamount = bcamount;
	}

	public List<CostCompletionBean> getSubdetailList() {
		return subdetailList;
	}

	public void setSubdetailList(List<CostCompletionBean> subdetailList) {
		this.subdetailList = subdetailList;
	}

	public boolean isSubListStatus() {
		return isSubListStatus;
	}

	public void setSubListStatus(boolean isSubListStatus) {
		this.isSubListStatus = isSubListStatus;
	}

	public String getAhcode() {
		return ahcode;
	}

	public void setAhcode(String ahcode) {
		this.ahcode = ahcode;
	}

	public List<CostCompletionBean> getDetailList() {
		return detailList;
	}

	public void setDetailList(List<CostCompletionBean> detailList) {
		this.detailList = detailList;
	}

	public int getRowindex() {
		return rowindex;
	}

	public void setRowindex(int rowindex) {
		this.rowindex = rowindex;
	}

	public String getJvDate() {
		return jvDate;
	}

	public void setJvDate(String jvDate) {
		this.jvDate = jvDate;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public String getMonth() {
		return month;
	}

	public void setMonth(String month) {
		this.month = month;
	}

	public String getMethod() {
		return method;
	}

	public void setMethod(String method) {
		this.method = method;
	}

	public Double getCredit() {
		return credit;
	}

	public void setCredit(Double credit) {
		this.credit = credit;
	}

	public Double getDebit() {
		return debit;
	}

	public void setDebit(Double debit) {
		this.debit = debit;
	}

	public String getVesselId() {
		return vesselId;
	}

	public void setVesselId(String vesselId) {
		this.vesselId = vesselId;
	}

	public String getVoyageId() {
		return voyageId;
	}

	public void setVoyageId(String voyageId) {
		this.voyageId = voyageId;
	}

	public String getVesselCode() {
		return vesselCode;
	}

	public void setVesselCode(String vesselCode) {
		this.vesselCode = vesselCode;
	}

	public String getVoyageCode() {
		return voyageCode;
	}

	public void setVoyageCode(String voyageCode) {
		this.voyageCode = voyageCode;
	}

	public String getSaildate() {
		return saildate;
	}

	public void setSaildate(String saildate) {
		this.saildate = saildate;
	}

	public String getWeek() {
		return week;
	}

	public void setWeek(String week) {
		this.week = week;
	}

	public String getYear() {
		return year;
	}

	public void setYear(String year) {
		this.year = year;
	}

	public String getPort() {
		return port;
	}

	public void setPort(String port) {
		this.port = port;
	}

	public String getAccountHead() {
		return accountHead;
	}

	public void setAccountHead(String accountHead) {
		this.accountHead = accountHead;
	}

	public String getRotation() {
		return rotation;
	}

	public void setRotation(String rotation) {
		this.rotation = rotation;
	}

	public Double getProvision() {
		return provision;
	}

	public void setProvision(Double provision) {
		this.provision = provision;
	}

	public String getOppAcctHead1() {
		return oppAcctHead1;
	}

	public void setOppAcctHead1(String oppAcctHead1) {
		this.oppAcctHead1 = oppAcctHead1;
	}

}
