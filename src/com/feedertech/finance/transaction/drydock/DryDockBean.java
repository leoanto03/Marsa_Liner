package com.feedertech.finance.transaction.drydock;

public class DryDockBean {
	private String	vessel;
	private String	code;
	private int	size;
	private String	builtyr;
	private String nextdueyr;
	private double budget;
	private String createdby;
	public String getCode() {
		return code;
	}
	public String getCreatedby() {
		return createdby;
	}
	public void setCreatedby(String createdby) {
		this.createdby = createdby;
	}
	public void setCode(String code) {
		this.code = code;
	}
	private String bwtstobeinstalled;
	private double bwtsbudget;
	private double totalbudget;
	
	private String scrapage;
	private String nsnfinanced;
	public String getVessel() {
		return vessel;
	}
	public void setVessel(String vessel) {
		this.vessel = vessel;
	}
	public int getSize() {
		return size;
	}
	public void setSize(int size) {
		this.size = size;
	}
	public String getBuiltyr() {
		return builtyr;
	}
	public void setBuiltyr(String builtyr) {
		this.builtyr = builtyr;
	}
	public String getNextdueyr() {
		return nextdueyr;
	}
	public void setNextdueyr(String nextdueyr) {
		this.nextdueyr = nextdueyr;
	}
	private boolean success;
	public double getBudget() {
		return budget;
	}
	public boolean isSuccess() {
		return success;
	}
	public void setSuccess(boolean success) {
		this.success = success;
	}
	public void setBudget(double budget) {
		this.budget = budget;
	}
	public String getBwtstobeinstalled() {
		return bwtstobeinstalled;
	}
	public void setBwtstobeinstalled(String bwtstobeinstalled) {
		this.bwtstobeinstalled = bwtstobeinstalled;
	}
	public double getBwtsbudget() {
		return bwtsbudget;
	}
	public void setBwtsbudget(double bwtsbudget) {
		this.bwtsbudget = bwtsbudget;
	}
	public double getTotalbudget() {
		return totalbudget;
	}
	public void setTotalbudget(double totalbudget) {
		this.totalbudget = totalbudget;
	}
	public String getScrapage() {
		return scrapage;
	}
	public void setScrapage(String scrapage) {
		this.scrapage = scrapage;
	}
	public String getNsnfinanced() {
		return nsnfinanced;
	}
	public void setNsnfinanced(String nsnfinanced) {
		this.nsnfinanced = nsnfinanced;
	}
	public String getMonthlyreserve() {
		return monthlyreserve;
	}
	public void setMonthlyreserve(String monthlyreserve) {
		this.monthlyreserve = monthlyreserve;
	}
	public String getDaystodrydock() {
		return daystodrydock;
	}
	public void setDaystodrydock(String daystodrydock) {
		this.daystodrydock = daystodrydock;
	}
	public String getMonthstodrydock() {
		return monthstodrydock;
	}
	public void setMonthstodrydock(String monthstodrydock) {
		this.monthstodrydock = monthstodrydock;
	}
	public String getReserveforthismonth() {
		return reserveforthismonth;
	}
	public void setReserveforthismonth(String reserveforthismonth) {
		this.reserveforthismonth = reserveforthismonth;
	}
	private String monthlyreserve;
	private String daystodrydock;
	private String monthstodrydock;
	private String reserveforthismonth;
}
