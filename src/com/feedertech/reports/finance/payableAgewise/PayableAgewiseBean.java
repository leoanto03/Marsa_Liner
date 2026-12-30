package com.feedertech.reports.finance.payableAgewise;

import java.util.ArrayList;
import java.util.List;

public class PayableAgewiseBean {
	private String fromDate;
	private String toDate;
	private String supplierCode;
	private String supplierName;
	private double below15Days;
	private double days30;
	private double days45;
	private double days60;
	private double days90;
	private double days180;
	private double above180days;

	private double below15DaysAed;
	private double days30Aed;
	public double getBelow15DaysAed() {
		return below15DaysAed;
	}

	public void setBelow15DaysAed(double below15DaysAed) {
		this.below15DaysAed = below15DaysAed;
	}

	public double getDays30Aed() {
		return days30Aed;
	}

	public void setDays30Aed(double days30Aed) {
		this.days30Aed = days30Aed;
	}

	public double getDays45Aed() {
		return days45Aed;
	}

	public void setDays45Aed(double days45Aed) {
		this.days45Aed = days45Aed;
	}

	public double getDays60Aed() {
		return days60Aed;
	}

	public void setDays60Aed(double days60Aed) {
		this.days60Aed = days60Aed;
	}

	public double getDays90Aed() {
		return days90Aed;
	}

	public void setDays90Aed(double days90Aed) {
		this.days90Aed = days90Aed;
	}

	public double getDays180Aed() {
		return days180Aed;
	}

	public void setDays180Aed(double days180Aed) {
		this.days180Aed = days180Aed;
	}

	public double getAbove180daysAed() {
		return above180daysAed;
	}

	public void setAbove180daysAed(double above180daysAed) {
		this.above180daysAed = above180daysAed;
	}

	public double getBalanceAmounAed() {
		return balanceAmounAed;
	}

	public void setBalanceAmounAed(double balanceAmounAed) {
		this.balanceAmounAed = balanceAmounAed;
	}

	// AED balance for the breakup sub-grid (maps DB column 'balanceamountaed')
	private double balanceAmountAed;
	public double getBalanceAmountAed() { return balanceAmountAed; }
	public void setBalanceAmountAed(double balanceAmountAed) { this.balanceAmountAed = balanceAmountAed; }

	private double days45Aed;
	private double days60Aed;
	private double days90Aed;
	private double days180Aed;
	private double above180daysAed;
	private double balanceAmounAed;

	private String invoiceNo;
	private String invoiceDate;

	private String companyCode;
	private String companyName;

	private double invoiceAmount;
	private double balanceAmount;
	private List<PayableAgewiseBean> alPayableAgewiseHdr;
	private List<PayableAgewiseBean> alPayableAgewiseDtl;
	private ArrayList objCompanyCodes;
	private double total;
	private double totalAed;

	private double totalinvoiced;
	private double totalpaid;
	private double balance;
     
	private String accountcheck;
	
	
	
	
	
	public String getAccountcheck() {
		return accountcheck;
	}

	public void setAccountcheck(String accountcheck) {
		this.accountcheck = accountcheck;
	}

	public List<PayableAgewiseBean> getAlPayableAgewiseHdr() {
		return alPayableAgewiseHdr;
	}

	public void setAlPayableAgewiseHdr(List<PayableAgewiseBean> alPayableAgewiseHdr) {
		this.alPayableAgewiseHdr = alPayableAgewiseHdr;
	}

	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

	public double getDays60() {
		return days60;
	}

	public void setDays60(double days60) {
		this.days60 = days60;
	}

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public double getBelow15Days() {
		return below15Days;
	}

	public void setBelow15Days(double below15Days) {
		this.below15Days = below15Days;
	}

	public double getDays30() {
		return days30;
	}

	public void setDays30(double days30) {
		this.days30 = days30;
	}

	public double getDays45() {
		return days45;
	}

	public void setDays45(double days45) {
		this.days45 = days45;
	}

	public double getDays90() {
		return days90;
	}

	public void setDays90(double days90) {
		this.days90 = days90;
	}

	public double getDays180() {
		return days180;
	}

	public void setDays180(double days180) {
		this.days180 = days180;
	}

	public double getAbove180days() {
		return above180days;
	}

	public void setAbove180days(double above180days) {
		this.above180days = above180days;
	}

	public String getInvoiceNo() {
		return invoiceNo;
	}

	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}

	public String getInvoiceDate() {
		return invoiceDate;
	}

	public void setInvoiceDate(String invoiceDate) {
		this.invoiceDate = invoiceDate;
	}

	public double getInvoiceAmount() {
		return invoiceAmount;
	}

	public void setInvoiceAmount(double invoiceAmount) {
		this.invoiceAmount = invoiceAmount;
	}

	public double getBalanceAmount() {
		return balanceAmount;
	}

	public void setBalanceAmount(double balanceAmount) {
		this.balanceAmount = balanceAmount;
	}

	public List<PayableAgewiseBean> getAlPayableAgewiseDtl() {
		return alPayableAgewiseDtl;
	}

	public void setAlPayableAgewiseDtl(List<PayableAgewiseBean> alPayableAgewiseDtl) {
		this.alPayableAgewiseDtl = alPayableAgewiseDtl;
	}

	public String getSupplierCode() {
		return supplierCode;
	}

	public void setSupplierCode(String supplierCode) {
		this.supplierCode = supplierCode;
	}

	public String getSupplierName() {
		return supplierName;
	}

	public void setSupplierName(String supplierName) {
		this.supplierName = supplierName;
	}

	public String getCompanyCode() {
		return companyCode;
	}

	public void setCompanyCode(String companyCode) {
		this.companyCode = companyCode;
	}

	public String getCompanyName() {
		return companyName;
	}

	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	public ArrayList getObjCompanyCodes() {
		return objCompanyCodes;
	}

	public void setObjCompanyCodes(ArrayList objCompanyCodes) {
		this.objCompanyCodes = objCompanyCodes;
	}

	public String getToDate() {
		return toDate;
	}

	public void setToDate(String toDate) {
		this.toDate = toDate;
	}

	public double getTotalinvoiced() {
		return totalinvoiced;
	}

	public void setTotalinvoiced(double totalinvoiced) {
		this.totalinvoiced = totalinvoiced;
	}

	public double getTotalpaid() {
		return totalpaid;
	}

	public void setTotalpaid(double totalpaid) {
		this.totalpaid = totalpaid;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public double getTotalAed() {
		return totalAed;
	}

	public void setTotalAed(double totalAed) {
		this.totalAed = totalAed;
	}

	// ── Supplier SOA popup additional fields ─────────────────────────────────
	private String partyInvoiceNo;
	private String partyInvoiceDate;
	private String currency;
	private double amount;
	private double paidAmount;
	private String payVoucherNo;
	private String payDate;
	private String chequeNo;
	private String description;

	// Ageing summary (for popup totals) — reuse buckets aligned with receivable popup
	private double days0to15;
	private double days16to30;
	private double days31to45;
	private double days46to60;
	private double above60;
	private double above90;
	private double above100;
	private double above120;
	private double above180;
	private double unAdjusted;
	private double totalAmount;

	public String getPartyInvoiceNo()       { return partyInvoiceNo;   }
	public void   setPartyInvoiceNo(String v) { this.partyInvoiceNo = v; }

	public String getPartyInvoiceDate()     { return partyInvoiceDate; }
	public void   setPartyInvoiceDate(String v) { this.partyInvoiceDate = v; }

	public String getCurrency()             { return currency;         }
	public void   setCurrency(String v)     { this.currency = v;       }

	public double getAmount()               { return amount;           }
	public void   setAmount(double v)       { this.amount = v;         }

	public double getPaidAmount()           { return paidAmount;       }
	public void   setPaidAmount(double v)   { this.paidAmount = v;     }

	// Alias accessors that route to the existing `balance` field
	public double getBalanceField()         { return getBalance();     }
	public void   setBalanceField(double v) { setBalance(v);           }

	public String getPayVoucherNo()         { return payVoucherNo;     }
	public void   setPayVoucherNo(String v) { this.payVoucherNo = v;   }

	public String getPayDate()              { return payDate;          }
	public void   setPayDate(String v)      { this.payDate = v;        }

	public String getChequeNo()             { return chequeNo;         }
	public void   setChequeNo(String v)     { this.chequeNo = v;       }

	public String getDescription()          { return description;      }
	public void   setDescription(String v)  { this.description = v;    }

	public double getDays0to15()            { return days0to15;        }
	public void   setDays0to15(double v)    { this.days0to15 = v;      }

	public double getDays16to30()           { return days16to30;       }
	public void   setDays16to30(double v)   { this.days16to30 = v;     }

	public double getDays31to45()           { return days31to45;       }
	public void   setDays31to45(double v)   { this.days31to45 = v;     }

	public double getDays46to60()           { return days46to60;       }
	public void   setDays46to60(double v)   { this.days46to60 = v;     }

	public double getAbove60()              { return above60;          }
	public void   setAbove60(double v)      { this.above60 = v;        }

	public double getAbove90()              { return above90;          }
	public void   setAbove90(double v)      { this.above90 = v;        }

	public double getAbove100()             { return above100;         }
	public void   setAbove100(double v)     { this.above100 = v;       }

	public double getAbove120()             { return above120;         }
	public void   setAbove120(double v)     { this.above120 = v;       }

	public double getAbove180popup()        { return above180;         }
	public void   setAbove180popup(double v){ this.above180 = v;       }

	public double getUnAdjusted()           { return unAdjusted;       }
	public void   setUnAdjusted(double v)   { this.unAdjusted = v;     }

	public double getTotalAmount()          { return totalAmount;      }
	public void   setTotalAmount(double v)  { this.totalAmount = v;    }

	// ── With Zero / Without Zero filter (View Report + Export Excel) ─────────
	// null or true = With Zero (default); false = drop suppliers whose balance
	// in the selected currency is zero.
	private Boolean withZero;

	public Boolean getWithZero()            { return withZero;         }
	public void   setWithZero(Boolean v)    { this.withZero = v;       }
}
