package com.feedertech.reports.finance.profitandloss;

import java.util.List;

public class ProfitAndLossBean {

	private String groupHeadCode;
	private String groupHeadName;
	private double creditAmount;
	private double debitAmount;
	private double amount;
	private double creditAmount1;
	private double debitAmount1;
	private double amount1;
	private String fromDate;
	private String toDate;
	private String company;

	private String groupname;
private String groupid;	
private String id;
private String text;
private String companyCode;

	private List<ProfitAndLossBean> lGroupHeadLevelList;
	private List<ProfitAndLossBean> lSubGroupLevelList;
	private List<ProfitAndLossBean> lAccountHeadLevelList;

	// code added for new format
	
	private double groupAmount;
	private double groupAmount1;
	private String accountHeadCode;
	private String accountHeadName;
	private String subGroupCode;
	
	
	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getGroupHeadCode() {
		return groupHeadCode;
	}

	public void setGroupHeadCode(String groupHeadCode) {
		this.groupHeadCode = groupHeadCode;
	}

	public String getGroupHeadName() {
		return groupHeadName;
	}

	public void setGroupHeadName(String groupHeadName) {
		this.groupHeadName = groupHeadName;
	}

	public double getCreditAmount() {
		return creditAmount;
	}

	public void setCreditAmount(double creditAmount) {
		this.creditAmount = creditAmount;
	}

	public double getDebitAmount() {
		return debitAmount;
	}

	public void setDebitAmount(double debitAmount) {
		this.debitAmount = debitAmount;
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

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
	}

	public List<ProfitAndLossBean> getlGroupHeadLevelList() {
		return lGroupHeadLevelList;
	}

	public void setlGroupHeadLevelList(List<ProfitAndLossBean> lGroupHeadLevelList) {
		this.lGroupHeadLevelList = lGroupHeadLevelList;
	}

	public List<ProfitAndLossBean> getlSubGroupLevelList() {
		return lSubGroupLevelList;
	}

	public void setlSubGroupLevelList(List<ProfitAndLossBean> lSubGroupLevelList) {
		this.lSubGroupLevelList = lSubGroupLevelList;
	}

	public List<ProfitAndLossBean> getlAccountHeadLevelList() {
		return lAccountHeadLevelList;
	}

	public void setlAccountHeadLevelList(List<ProfitAndLossBean> lAccountHeadLevelList) {
		this.lAccountHeadLevelList = lAccountHeadLevelList;
	}

	public double getGroupAmount() {
		return groupAmount;
	}

	public void setGroupAmount(double groupAmount) {
		this.groupAmount = groupAmount;
	}

	public String getAccountHeadCode() {
		return accountHeadCode;
	}

	public void setAccountHeadCode(String accountHeadCode) {
		this.accountHeadCode = accountHeadCode;
	}

	public String getAccountHeadName() {
		return accountHeadName;
	}

	public void setAccountHeadName(String accountHeadName) {
		this.accountHeadName = accountHeadName;
	}

	public String getSubGroupCode() {
		return subGroupCode;
	}

	public void setSubGroupCode(String subGroupCode) {
		this.subGroupCode = subGroupCode;
	}

	public String getGroupname() {
		return groupname;
	}

	public void setGroupname(String groupname) {
		this.groupname = groupname;
	}

	public String getGroupid() {
		return groupid;
	}

	public void setGroupid(String groupid) {
		this.groupid = groupid;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}

	public double getCreditAmount1() {
		return creditAmount1;
	}

	public void setCreditAmount1(double creditAmount1) {
		this.creditAmount1 = creditAmount1;
	}

	public double getDebitAmount1() {
		return debitAmount1;
	}

	public void setDebitAmount1(double debitAmount1) {
		this.debitAmount1 = debitAmount1;
	}

	public double getAmount1() {
		return amount1;
	}

	public void setAmount1(double amount1) {
		this.amount1 = amount1;
	}

	public double getGroupAmount1() {
		return groupAmount1;
	}

	public void setGroupAmount1(double groupAmount1) {
		this.groupAmount1 = groupAmount1;
	}

	
//------------------------------------------------------------------------------
	
	

	
	private String metric;
	private int year;
	private int month;

	private double openingBalance;
	
	private String vesselName;
    private String imoNo;
    private String flag;
    private String classCode;
    private String yearPlaceBuild;
    private String breadth;
    private String fuelOilType;
    private String loaLbp;
    private String lanemeter;
    private String cbm;
    private String m2;
    private String openm2;
    private String closedm2;
    private String stern;
    private String quarter;
    private String side;

    private String sailingMonthYear;
	private double totalvolumespermonth;
	private int voyageCountPerMonth;
	private int vesselCountPerMonth;
	private String noOfTimeCharterDays;
	
	private String headerMetrics;

	private String monthYear;
	
	    
		
	//FOR P&L Voyage
    private String invoiceNo;         
    private String vesselCode;        
    private String voyageCode;       
    private String portCall;         
    private String startDt;          
    private String endDt; 
    private String sectorCode;
    private double freights;         
    private double intermediateTrans; 
    private double hireRev;           
    private double bunkerRev;        
    private double portRev;          
    private double otherRev;         
    private double wagesSalaries;    
    private double hireExp;          
    private double bunkerExp;        
    private double portExp;         
    private double canalandTrans;    
    private double stevedore;   
    private double survey;
    private double freightTs;        
    private double intermediateTransTwo; 
    private double insurance;        
    private double cargoOperationExp; 
    private double otherExp;   
    private double totalExpenses;
    private double totalRevenue;
    private double netProfitLoss;
    
    //For AR Ageing
    private String payercode;
    private String customerNature;
    private String customercode;
    private String customername;
    private String payername;
    private String paymentcentername;
    private String location;
    private String remarks;

    private double balanceamount;
    private double days0to30;
    private double days30to60;
    private double days60to90;
    private double days90to120;
    private double days120andabove;
    private double total;
    
    //For Ap Ageing
    private String suppliercode;
    private String supplierName;
    private String supplierNature;
    
    //For Budget 
    private double jan;
    private double feb;
    private double mar;
    private double apr;
    private double may;
    private double jun;
    private double jul;
    private double aug;
    private double sep;
    private double oct;
    private double nov;
    private double decm;
    private int slno;
    private double budgetTotal;
		
    
    private String fileName;
	public double getJan() {
		return jan;
	}
	public void setJan(double jan) {
		this.jan = jan;
	}
	public double getFeb() {
		return feb;
	}
	public void setFeb(double feb) {
		this.feb = feb;
	}
	public double getMar() {
		return mar;
	}
	public void setMar(double mar) {
		this.mar = mar;
	}
	public double getApr() {
		return apr;
	}
	public void setApr(double apr) {
		this.apr = apr;
	}
	public double getMay() {
		return may;
	}
	public void setMay(double may) {
		this.may = may;
	}
	public double getJun() {
		return jun;
	}
	public void setJun(double jun) {
		this.jun = jun;
	}
	public double getJul() {
		return jul;
	}
	public void setJul(double jul) {
		this.jul = jul;
	}
	public double getAug() {
		return aug;
	}
	public void setAug(double aug) {
		this.aug = aug;
	}
	public double getSep() {
		return sep;
	}
	public void setSep(double sep) {
		this.sep = sep;
	}
	public double getOct() {
		return oct;
	}
	public void setOct(double oct) {
		this.oct = oct;
	}
	public double getNov() {
		return nov;
	}
	public void setNov(double nov) {
		this.nov = nov;
	}
	public double getDecm() {
		return decm;
	}
	public void setDecm(double decm) {
		this.decm = decm;
	}
	public String getPayercode() {
		return payercode;
	}
	public void setPayercode(String payercode) {
		this.payercode = payercode;
	}
	public String getCustomerNature() {
		return customerNature;
	}
	public void setCustomerNature(String customerNature) {
		this.customerNature = customerNature;
	}
	public String getCustomercode() {
		return customercode;
	}
	public void setCustomercode(String customercode) {
		this.customercode = customercode;
	}
	public String getCustomername() {
		return customername;
	}
	public void setCustomername(String customername) {
		this.customername = customername;
	}
	public String getPayername() {
		return payername;
	}
	public void setPayername(String payername) {
		this.payername = payername;
	}
	public String getPaymentcentername() {
		return paymentcentername;
	}
	public void setPaymentcentername(String paymentcentername) {
		this.paymentcentername = paymentcentername;
	}
	public String getLocation() {
		return location;
	}
	public void setLocation(String location) {
		this.location = location;
	}
	public String getRemarks() {
		return remarks;
	}
	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}
	public double getBalanceamount() {
		return balanceamount;
	}
	public void setBalanceamount(double balanceamount) {
		this.balanceamount = balanceamount;
	}
	public double getDays0to30() {
		return days0to30;
	}
	public void setDays0to30(double days0to30) {
		this.days0to30 = days0to30;
	}
	public double getDays30to60() {
		return days30to60;
	}
	public void setDays30to60(double days30to60) {
		this.days30to60 = days30to60;
	}
	public double getDays60to90() {
		return days60to90;
	}
	public void setDays60to90(double days60to90) {
		this.days60to90 = days60to90;
	}
	public double getDays90to120() {
		return days90to120;
	}
	public void setDays90to120(double days90to120) {
		this.days90to120 = days90to120;
	}
	public double getDays120andabove() {
		return days120andabove;
	}
	public void setDays120andabove(double days120andabove) {
		this.days120andabove = days120andabove;
	}
		public String getInvoiceNo() {
			return invoiceNo;
		}
		public void setInvoiceNo(String invoiceNo) {
			this.invoiceNo = invoiceNo;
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
		public String getPortCall() {
			return portCall;
		}
		public void setPortCall(String portCall) {
			this.portCall = portCall;
		}
		public String getStartDt() {
			return startDt;
		}
		public void setStartDt(String startDt) {
			this.startDt = startDt;
		}
		public String getEndDt() {
			return endDt;
		}
		public void setEndDt(String endDt) {
			this.endDt = endDt;
		}
		public double getFreights() {
			return freights;
		}
		public void setFreights(double freights) {
			this.freights = freights;
		}
		public double getIntermediateTrans() {
			return intermediateTrans;
		}
		public void setIntermediateTrans(double intermediateTrans) {
			this.intermediateTrans = intermediateTrans;
		}
		public double getHireRev() {
			return hireRev;
		}
		public void setHireRev(double hireRev) {
			this.hireRev = hireRev;
		}
		public double getBunkerRev() {
			return bunkerRev;
		}
		public void setBunkerRev(double bunkerRev) {
			this.bunkerRev = bunkerRev;
		}
		public double getPortRev() {
			return portRev;
		}
		public void setPortRev(double portRev) {
			this.portRev = portRev;
		}
		public double getOtherRev() {
			return otherRev;
		}
		public void setOtherRev(double otherRev) {
			this.otherRev = otherRev;
		}
		public double getWagesSalaries() {
			return wagesSalaries;
		}
		public void setWagesSalaries(double wagesSalaries) {
			this.wagesSalaries = wagesSalaries;
		}
		public double getHireExp() {
			return hireExp;
		}
		public void setHireExp(double hireExp) {
			this.hireExp = hireExp;
		}
		public double getBunkerExp() {
			return bunkerExp;
		}
		public void setBunkerExp(double bunkerExp) {
			this.bunkerExp = bunkerExp;
		}
		public double getPortExp() {
			return portExp;
		}
		public void setPortExp(double portExp) {
			this.portExp = portExp;
		}
		public double getCanalandTrans() {
			return canalandTrans;
		}
		public void setCanalandTrans(double canalandTrans) {
			this.canalandTrans = canalandTrans;
		}
		public double getStevedore() {
			return stevedore;
		}
		public void setStevedore(double stevedore) {
			this.stevedore = stevedore;
		}
		public double getFreightTs() {
			return freightTs;
		}
		public void setFreightTs(double freightTs) {
			this.freightTs = freightTs;
		}
		public double getIntermediateTransTwo() {
			return intermediateTransTwo;
		}
		public void setIntermediateTransTwo(double intermediateTransTwo) {
			this.intermediateTransTwo = intermediateTransTwo;
		}
		public double getInsurance() {
			return insurance;
		}
		public void setInsurance(double insurance) {
			this.insurance = insurance;
		}
		public double getCargoOperationExp() {
			return cargoOperationExp;
		}
		public void setCargoOperationExp(double cargoOperationExp) {
			this.cargoOperationExp = cargoOperationExp;
		}
		public double getOtherExp() {
			return otherExp;
		}
		public void setOtherExp(double otherExp) {
			this.otherExp = otherExp;
		}
		public String getHeaderMetrics() {
			return headerMetrics;
		}
		public void setHeaderMetrics(String headerMetrics) {
			this.headerMetrics = headerMetrics;
		}

		public String getMonthYear() {
			return monthYear;
		}
		public void setMonthYear(String monthYear) {
			this.monthYear = monthYear;
		}
	
		public String getSailingMonthYear() {
			return sailingMonthYear;
		}
		public void setSailingMonthYear(String sailingMonthYear) {
			this.sailingMonthYear = sailingMonthYear;
		}
		public double getTotalvolumespermonth() {
			return totalvolumespermonth;
		}
		public void setTotalvolumespermonth(double totalvolumespermonth) {
			this.totalvolumespermonth = totalvolumespermonth;
		}
		public int getVoyageCountPerMonth() {
			return voyageCountPerMonth;
		}
		public void setVoyageCountPerMonth(int voyageCountPerMonth) {
			this.voyageCountPerMonth = voyageCountPerMonth;
		}
		public int getVesselCountPerMonth() {
			return vesselCountPerMonth;
		}
		public void setVesselCountPerMonth(int vesselCountPerMonth) {
			this.vesselCountPerMonth = vesselCountPerMonth;
		}
	public String getVesselName() {
			return vesselName;
		}
		public void setVesselName(String vesselName) {
			this.vesselName = vesselName;
		}
		public String getImoNo() {
			return imoNo;
		}
		public void setImoNo(String imoNo) {
			this.imoNo = imoNo;
		}
		public String getFlag() {
			return flag;
		}
		public void setFlag(String flag) {
			this.flag = flag;
		}
		public String getClassCode() {
			return classCode;
		}
		public void setClassCode(String classCode) {
			this.classCode = classCode;
		}
		public String getYearPlaceBuild() {
			return yearPlaceBuild;
		}
		public void setYearPlaceBuild(String yearPlaceBuild) {
			this.yearPlaceBuild = yearPlaceBuild;
		}
		public String getBreadth() {
			return breadth;
		}
		public void setBreadth(String breadth) {
			this.breadth = breadth;
		}
		public String getFuelOilType() {
			return fuelOilType;
		}
		public void setFuelOilType(String fuelOilType) {
			this.fuelOilType = fuelOilType;
		}
		public String getLoaLbp() {
			return loaLbp;
		}
		public void setLoaLbp(String loaLbp) {
			this.loaLbp = loaLbp;
		}
		public String getLanemeter() {
			return lanemeter;
		}
		public void setLanemeter(String lanemeter) {
			this.lanemeter = lanemeter;
		}
		public String getCbm() {
			return cbm;
		}
		public void setCbm(String cbm) {
			this.cbm = cbm;
		}
		public String getM2() {
			return m2;
		}
		public void setM2(String m2) {
			this.m2 = m2;
		}
		public String getOpenm2() {
			return openm2;
		}
		public void setOpenm2(String openm2) {
			this.openm2 = openm2;
		}
		public String getClosedm2() {
			return closedm2;
		}
		public void setClosedm2(String closedm2) {
			this.closedm2 = closedm2;
		}
		public String getStern() {
			return stern;
		}
		public void setStern(String stern) {
			this.stern = stern;
		}
		public String getQuarter() {
			return quarter;
		}
		public void setQuarter(String quarter) {
			this.quarter = quarter;
		}
		public String getSide() {
			return side;
		}
		public void setSide(String side) {
			this.side = side;
		}
	public String getMetric() {
		return metric;
	}
	public void setMetric(String metric) {
		this.metric = metric;
	}
	public int getYear() {
		return year;
	}
	public void setYear(int year) {
		this.year = year;
	}
	public int getMonth() {
		return month;
	}
	public void setMonth(int month) {
		this.month = month;
	}
	
	public double getOpeningBalance() {
		return openingBalance;
	}
	public void setOpeningBalance(double openingBalance) {
		this.openingBalance = openingBalance;
	}
	
	
	public String getNoOfTimeCharterDays() {
		return noOfTimeCharterDays;
	}
	public void setNoOfTimeCharterDays(String noOfTimeCharterDays) {
		this.noOfTimeCharterDays = noOfTimeCharterDays;
	}
	public String getSectorCode() {
		return sectorCode;
	}
	public void setSectorCode(String sectorCode) {
		this.sectorCode = sectorCode;
	}
	public double getTotalExpenses() {
		return totalExpenses;
	}
	public void setTotalExpenses(double totalExpenses) {
		this.totalExpenses = totalExpenses;
	}
	public double getTotalRevenue() {
		return totalRevenue;
	}
	public void setTotalRevenue(double totalRevenue) {
		this.totalRevenue = totalRevenue;
	}
	public double getNetProfitLoss() {
		return netProfitLoss;
	}
	public void setNetProfitLoss(double netProfitLoss) {
		this.netProfitLoss = netProfitLoss;
	}
	public double getSurvey() {
		return survey;
	}
	public void setSurvey(double survey) {
		this.survey = survey;
	}
	public double getTotal() {
		return total;
	}
	public void setTotal(double total) {
		this.total = total;
	}
	public String getSuppliercode() {
		return suppliercode;
	}
	public void setSuppliercode(String suppliercode) {
		this.suppliercode = suppliercode;
	}
	public String getSupplierName() {
		return supplierName;
	}
	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}
	public String getSupplierNature() {
		return supplierNature;
	}
	public void setSupplierNature(String supplierNature) {
		this.supplierNature = supplierNature;
	}
	public int getSlno() {
		return slno;
	}
	public void setSlno(int slno) {
		this.slno = slno;
	}
	public double getBudgetTotal() {
		return budgetTotal;
	}
	public void setBudgetTotal(double budgetTotal) {
		this.budgetTotal = budgetTotal;
	}
	public String getFileName() {
		return fileName;
	}
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}
	
	
//	Bean for new export excel-voyage
	
	private String particulars;
    private String ledgerdate;
    private String supplier;
    private String customer;
    private String accounthead;

    private double debit;
    private double credit;
    private double lcdebit;
    private double lccredit;

    private String accountType;

    private double incomeusd;
    private double incomeaed;
    private double expenseusd;
    private double expenseaed;

    private String subGroupName;

    // ================= Getters & Setters =================

    public String getParticulars() {
        return particulars;
    }

    public void setParticulars(String particulars) {
        this.particulars = particulars;
    }

    public String getLedgerdate() {
        return ledgerdate;
    }

    public void setLedgerdate(String ledgerdate) {
        this.ledgerdate = ledgerdate;
    }

    public String getSupplier() {
        return supplier;
    }

    public void setSupplier(String supplier) {
        this.supplier = supplier;
    }

    public String getCustomer() {
        return customer;
    }

    public void setCustomer(String customer) {
        this.customer = customer;
    }

    public String getAccounthead() {
        return accounthead;
    }

    public void setAccounthead(String accounthead) {
        this.accounthead = accounthead;
    }

    public double getDebit() {
        return debit;
    }

    public void setDebit(double debit) {
        this.debit = debit;
    }

    public double getCredit() {
        return credit;
    }

    public void setCredit(double credit) {
        this.credit = credit;
    }

    public double getLcdebit() {
        return lcdebit;
    }

    public void setLcdebit(double lcdebit) {
        this.lcdebit = lcdebit;
    }

    public double getLccredit() {
        return lccredit;
    }

    public void setLccredit(double lccredit) {
        this.lccredit = lccredit;
    }
    
    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public double getIncomeusd() {
        return incomeusd;
    }

    public void setIncomeusd(double incomeusd) {
        this.incomeusd = incomeusd;
    }

    public double getIncomeaed() {
        return incomeaed;
    }

    public void setIncomeaed(double incomeaed) {
        this.incomeaed = incomeaed;
    }

    public double getExpenseusd() {
        return expenseusd;
    }

    public void setExpenseusd(double expenseusd) {
        this.expenseusd = expenseusd;
    }

    public double getExpenseaed() {
        return expenseaed;
    }

    public void setExpenseaed(double expenseaed) {
        this.expenseaed = expenseaed;
    }

    public String getSubGroupName() {
        return subGroupName;
    }

    public void setSubGroupName(String subGroupName) {
        this.subGroupName = subGroupName;
    }
	
	
	
}




