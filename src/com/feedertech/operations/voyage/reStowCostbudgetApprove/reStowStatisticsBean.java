package com.feedertech.operations.voyage.reStowCostbudgetApprove;

public class reStowStatisticsBean {

	
	
	private Integer opencnt;
	private Integer aprcnt;
	private Integer folupcnt;
	private Integer rejcnt;
	private Integer poacnt;
	private Integer oarcnt;
	private Integer tot;
    private  Integer autocloseCnt;

	private String month;
	private String user;
	private String typec;
	private Double y ;
 	private String name;
	private String color;
	
	
	
	private String tat;

	private String userName;

	private String sectorCode;
	private String portCode;

	
	private String users;
	private String sts;
    private Integer valpoint;
	private Integer rank;
	private String status;
	private Double valcnt;
	private String yrMonthRng;
	
	private String year;

	private Integer pendcnt;
	private String splAvgTAT;
	
	
	public String getSplAvgTAT() {
		return splAvgTAT;
	}
	public void setSplAvgTAT(String splAvgTAT) {
		this.splAvgTAT = splAvgTAT;
	}
	public Integer getOarcnt() {
		return oarcnt;
	}
	public void setOarcnt(Integer oarcnt) {
		this.oarcnt = oarcnt;
	}
	public Integer getPoacnt() {
		return poacnt;
	}
	public void setPoacnt(Integer poacnt) {
		this.poacnt = poacnt;
	}
	public Integer getOpencnt() {
		return opencnt;
	}
	public void setOpencnt(Integer opencnt) {
		this.opencnt = opencnt;
	}
	public Integer getAprcnt() {
		return aprcnt;
	}
	public void setAprcnt(Integer aprcnt) {
		this.aprcnt = aprcnt;
	}
	public Integer getFolupcnt() {
		return folupcnt;
	}
	public void setFolupcnt(Integer folupcnt) {
		this.folupcnt = folupcnt;
	}
	public Integer getRejcnt() {
		return rejcnt;
	}
	public void setRejcnt(Integer rejcnt) {
		this.rejcnt = rejcnt;
	}
	public Integer getPendcnt() {
		return pendcnt;
	}
	public void setPendcnt(Integer pendcnt) {
		this.pendcnt = pendcnt;
	}
	public Integer getTot() {
		return tot;
	}
	public void setTot(Integer tot) {
		this.tot = tot;
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getTypec() {
		return typec;
	}
	public void setTypec(String typec) {
		this.typec = typec;
	}
	public Double getY() {
		return y;
	}
	public void setY(Double y) {
		this.y = y;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		this.color = color;
	}
	public Integer getAutocloseCnt() {
		return autocloseCnt;
	}
	public void setAutocloseCnt(Integer autocloseCnt) {
		this.autocloseCnt = autocloseCnt;
	}
	
	
	@Override
	public String toString() {
		
		return "DGstatisticsBean [opencnt=" + opencnt + ", aprcnt=" + aprcnt + ", folupcnt=" + folupcnt + ", rejcnt=" + rejcnt + ", tot=" + tot + ", month=" + month + ", typec="
				+ typec + ", y=" + y + ", name=" + name + ", color=" + color + ", year=" + year + ", pendcnt=" + pendcnt + "]";
			}
	
    private  Double  mailpertkt;
    private  Integer  avgMailperMonth;
	 
	public Integer getAvgMailperMonth() {
		return avgMailperMonth;
	}
	public void setAvgMailperMonth(Integer avgMailperMonth) {
		this.avgMailperMonth = avgMailperMonth;
	}
	public Double getMailpertkt() {
		return mailpertkt;
	}
	public void setMailpertkt(Double mailpertkt) {
		this.mailpertkt = mailpertkt;
	}
	public Integer getRank() {
		return rank;
	}
	public void setRank(Integer rank) {
		this.rank = rank;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	 
	public String getYrMonthRng() {
		return yrMonthRng;
	}
	public void setYrMonthRng(String yrMonthRng) {
		this.yrMonthRng = yrMonthRng;
	}
	public String getUsers() {
		return users;
	}
	public void setUsers(String users) {
		this.users = users;
	}
	public String getSts() {
		return sts;
	}
	public void setSts(String sts) {
		this.sts = sts;
	}
	public Integer getValpoint() {
		return valpoint;
	}
	public void setValpoint(Integer valpoint) {
		this.valpoint = valpoint;
	}
	public String getUser() {
		return user;
	}
	public void setUser(String user) {
		this.user = user;
	}
	public Double getValcnt() {
		return valcnt;
	}
	public void setValcnt(Double valcnt) {
		this.valcnt = valcnt;
	}
	public String getTat() {
		return tat;
	}
	public void setTat(String tat) {
		this.tat = tat;
	}
	public String getUserName() {
		return userName;
	}
	public void setUserName(String userName) {
		this.userName = userName;
	}
	public String getSectorCode() {
		return sectorCode;
	}
	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}
	public String getPortCode() {
		return portCode;
	}
	public void setPortCode(String portCode) {
		this.portCode = portCode;
	}
	 
	public Double getOpenamt() {
		return openamt;
	}
	public void setOpenamt(Double openamt) {
		this.openamt = openamt;
	}

	public Double getRejamt() {
		return rejamt;
	}
	public void setRejamt(Double rejamt) {
		this.rejamt = rejamt;
	}

	public Double getApramt() {
		return apramt;
	}
	public void setApramt(Double apramt) {
		this.apramt = apramt;
	}

	public Double getTolamt() {
		return tolamt;
	}
	public void setTolamt(Double tolamt) {
		this.tolamt = tolamt;
	}

	public Double getCmOptolamt() {
		return cmOptolamt;
	}
	public void setCmOptolamt(Double cmOptolamt) {
		this.cmOptolamt = cmOptolamt;
	}

	public Double getSttolamt() {
		return sttolamt;
	}
	public void setSttolamt(Double sttolamt) {
		this.sttolamt = sttolamt;
	}

	public Double getPlanOttolamt() {
		return planOttolamt;
	}
	public void setPlanOttolamt(Double planOttolamt) {
		this.planOttolamt = planOttolamt;
	}

	public String getMonthYear() {
		return monthYear;
	}
	public void setMonthYear(String monthYear) {
		this.monthYear = monthYear;
	}

	public Double getTotalAmt() {
		return totalAmt;
	}
	public void setTotalAmt(Double totalAmt) {
		this.totalAmt = totalAmt;
	}

	private Double openamt;
	private Double rejamt;
	private Double apramt;
	private Double tolamt;
    
	private Double cmOptolamt;
	private Double sttolamt;
	private Double planOttolamt;

	private String monthYear;

	private Double totalAmt;
	
	
}
