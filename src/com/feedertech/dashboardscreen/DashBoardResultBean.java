package com.feedertech.dashboardscreen;

import java.io.Serializable;
import java.util.List;

import com.feedertech.commercial.bunkerReport.BunkerReportBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.invoice.purchaseinvoice.PurchaseInvoiceListBean;
import com.feedertech.operations.dangerousGoods.DGstatisticsBean;
import com.feedertech.operations.loading.transModify.TransModifyBean;
import com.feedertech.salesmktg.bkgrequest.BookingRequest;

public class DashBoardResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private List<CsrDepartmentBean> csrDepartmentBeans;
	private List<CsrDepartmentBean> vesselNameList;
	private List<CsrDepartmentBean> voyageNameList;
	private List<OperationDepartmentBean> flsPendingList;
	private List<OperationDepartmentBean> unlockedPendingList;
	private List<FinanceDepartmentBean> pendingInvoiceList;
	private List<FinanceDepartmentBean> pendingBlList;
	private List<FinanceDepartmentBean> bankBalanceList;
	private List<FinanceDepartmentBean> cashBalanceList;
	private List<FinanceDepartmentBean> accPayableList;
	private List<FinanceDepartmentBean> accRecievableList;
	private List<AccountsAgeWiseBean> accPayables;
	private List<AccountsAgeWiseBean> accRecievables;
	private List<BunkerReportBean> supplierQuatityList;
	private List<BunkerReportBean> supplierAmountList;
	private List<SelectivityBean> vesselList;
	private List<SelectivityBean> voyageList;
	private VesselUtilizationReport utilizationReport;
	private ChartBean chartBean;
	private FinanceDepartmentBean creditNote;
	private int mailCount;
	private List<VesselUtilizationReport> utilizationReports;
	private List<BunkerReportBean> arrrivalList;
	private List<BookingRequest> bookingRequestList;
	private List<ScheduleMailLog> scheduleMailLogList;
	private List<UserToDo> userToDoList;
	private List<FinanceDepartmentBean> invoiceDelays;
	private List<BunkerReportBean> bunkerPendingList;
	private ChartBean unLockedCount;
	private ChartBean correctionAdviseCount;
	private ChartBean flsApprovalDelays;
	private ChartBean vesselDelay;
	private AdministratorBean summaryData;
	private List<AdministratorBean> wrpList;
	private List<AdministratorBean> customerDtl;
	private List<AdministratorBean> voyageCosting;
	private List<SelectivityBean> companyList;
	private List<SelectivityBean> serviceList;
	private List<SelectivityBean> approvedVoyageList;
	private List<OperationDepartmentBean> approvedLoadingWithVarianceList;
	
	private List<PurchaseInvoiceListBean> objPuInvHdrLstBean;
	private List<TransModifyBean> transModifyBean;
private int count;
private Integer LogCount;
private String message;

private String version;

private List<ChartBean>  cuslist;
 private List<ChartBean>  customerVolume;
 private List<ChartBean>  receivables;
 private List<ChartBean>  payables;
 private List<ChartBean>  payables1yr;
 private List<ChartBean>  payables1fyr;
 private List<ChartBean>  payablesMon;
 private List<ChartBean>  payablesWeek;
 private List<ChartBean>  receivables1yr;
 private List<ChartBean>  receivables1fyr;
 private List<ChartBean>  receivablesMon;
 private List<ChartBean>  receivablesWeek;
 private List<ChartBean>  bankBalance;
 private List<ChartBean>  list;
 private List<ChartBean>  list1;
 private List<ChartBean>  receivables1D;
 private List<ChartBean>  receivables5D;
 private List<ChartBean>  payables1D;
 private List<ChartBean>  payables5D;
 private List<ChartBean>  newCustomer;
 private List<ChartBean>  weeklyBilling;
 private List<ChartBean>  totalRevExp;
 private List<ChartBean>  receivablesList;
 private List<ChartBean>  payablesList;
 
 private String fromDate;
 private String toDate;
 private String sector;
 private String port;
 private String portOption;
 private String voyage;
 private String pol;
 private String portSeq;
 private String loadingId;
 private String sailing_dt;
 private String approved_dt;
 private String days;
 private String remarks;
 private Double weightagePercentage;
 private String portisocode;
 private Object speed;
 private String approved_date;
 private String personId;
 private double percentage;
 
 private String sch_start_date;
 private String sch_end_date;
 private String eosp;
 private String created_dt;
 private String person;
 private String created_date;
 private String deadline;
 private List<DGstatisticsBean> tdrCompletionStats;
 private String voyageClosingDelayReason;
 private int month;
 private int year;
 

 
public String getApproved_date() {
	return approved_date;
}

public void setApproved_date(String approved_date) {
	this.approved_date = approved_date;
}

public String getDeadline() {
	return deadline;
}

public void setDeadline(String deadline) {
	this.deadline = deadline;
}

public String getCreated_date() {
	return created_date;
}

public void setCreated_date(String created_date) {
	this.created_date = created_date;
}

public String getPerson() {
	return person;
}

public void setPerson(String person) {
	this.person = person;
}

public String getSch_start_date() {
	return sch_start_date;
}

public void setSch_start_date(String sch_start_date) {
	this.sch_start_date = sch_start_date;
}

public String getSch_end_date() {
	return sch_end_date;
}

public void setSch_end_date(String sch_end_date) {
	this.sch_end_date = sch_end_date;
}

public String getEosp() {
	return eosp;
}

public void setEosp(String eosp) {
	this.eosp = eosp;
}

public String getCreated_dt() {
	return created_dt;
}

public void setCreated_dt(String created_dt) {
	this.created_dt = created_dt;
}

public String getPortisocode() {
	return portisocode;
}

public void setPortisocode(String portisocode) {
	this.portisocode = portisocode;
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

public String getSector() {
	return sector;
}

public void setSector(String sector) {
	this.sector = sector;
}

public String getPort() {
	return port;
}

public void setPort(String port) {
	this.port = port;
}

public String getPortOption() {
	return portOption;
}

public void setPortOption(String portOption) {
	this.portOption = portOption;
}

public String getVoyage() {
	return voyage;
}

public void setVoyage(String voyage) {
	this.voyage = voyage;
}

public String getPol() {
	return pol;
}

public void setPol(String pol) {
	this.pol = pol;
}

public String getPortSeq() {
	return portSeq;
}

public void setPortSeq(String portSeq) {
	this.portSeq = portSeq;
}

public String getLoadingId() {
	return loadingId;
}

public void setLoadingId(String loadingId) {
	this.loadingId = loadingId;
}
 

public String getSailing_dt() {
	return sailing_dt;
}

public void setSailing_dt(String sailing_dt) {
	this.sailing_dt = sailing_dt;
}

public String getApproved_dt() {
	return approved_dt;
}

public void setApproved_dt(String approved_dt) {
	this.approved_dt = approved_dt;
}

public String getDays() {
	return days;
}

public void setDays(String days) {
	this.days = days;
}

	public Object getSpeed() {
	return speed;
}

public void setSpeed(Object speed) {
	this.speed = speed;
}

	public List<ChartBean> getReceivablesList() {
	return receivablesList;
}

public void setReceivablesList(List<ChartBean> receivablesList) {
	this.receivablesList = receivablesList;
}

public List<ChartBean> getPayablesList() {
	return payablesList;
}

public void setPayablesList(List<ChartBean> payablesList) {
	this.payablesList = payablesList;
}

	public List<ChartBean> getTotalRevExp() {
	return totalRevExp;
}

public void setTotalRevExp(List<ChartBean> totalRevExp) {
	this.totalRevExp = totalRevExp;
}

	public List<ChartBean> getWeeklyBilling() {
	return weeklyBilling;
}

public void setWeeklyBilling(List<ChartBean> weeklyBilling) {
	this.weeklyBilling = weeklyBilling;
}

	public List<ChartBean> getReceivables1D() {
	return receivables1D;
}

public void setReceivables1D(List<ChartBean> receivables1d) {
	receivables1D = receivables1d;
}

public List<ChartBean> getReceivables5D() {
	return receivables5D;
}

public void setReceivables5D(List<ChartBean> receivables5d) {
	receivables5D = receivables5d;
}

public List<ChartBean> getPayables1D() {
	return payables1D;
}

public void setPayables1D(List<ChartBean> payables1d) {
	payables1D = payables1d;
}

public List<ChartBean> getPayables5D() {
	return payables5D;
}

public void setPayables5D(List<ChartBean> payables5d) {
	payables5D = payables5d;
}

public List<ChartBean> getNewCustomer() {
	return newCustomer;
}

public void setNewCustomer(List<ChartBean> newCustomer) {
	this.newCustomer = newCustomer;
}

	public List<ChartBean> getList() {
		return list;
	}

	public void setList(List<ChartBean> list) {
		this.list = list;
	}

	public List<ChartBean> getList1() {
		return list1;
	}

	public void setList1(List<ChartBean> list1) {
		this.list1 = list1;
	}
 
	
	public List<ChartBean> getBankBalance() {
	return bankBalance;
}

public void setBankBalance(List<ChartBean> bankBalance) {
	this.bankBalance = bankBalance;
}

	public List<ChartBean> getReceivables() {
	return receivables;
}

public void setReceivables(List<ChartBean> receivables) {
	this.receivables = receivables;
}

public List<ChartBean> getPayables() {
	return payables;
}

public void setPayables(List<ChartBean> payables) {
	this.payables = payables;
}

public List<ChartBean> getPayables1yr() {
	return payables1yr;
}

public void setPayables1yr(List<ChartBean> payables1yr) {
	this.payables1yr = payables1yr;
}

public List<ChartBean> getPayables1fyr() {
	return payables1fyr;
}

public void setPayables1fyr(List<ChartBean> payables1fyr) {
	this.payables1fyr = payables1fyr;
}

public List<ChartBean> getPayablesMon() {
	return payablesMon;
}

public void setPayablesMon(List<ChartBean> payablesMon) {
	this.payablesMon = payablesMon;
}

public List<ChartBean> getPayablesWeek() {
	return payablesWeek;
}

public void setPayablesWeek(List<ChartBean> payablesWeek) {
	this.payablesWeek = payablesWeek;
}

public List<ChartBean> getReceivables1yr() {
	return receivables1yr;
}

public void setReceivables1yr(List<ChartBean> receivables1yr) {
	this.receivables1yr = receivables1yr;
}

public List<ChartBean> getReceivables1fyr() {
	return receivables1fyr;
}

public void setReceivables1fyr(List<ChartBean> receivables1fyr) {
	this.receivables1fyr = receivables1fyr;
}

public List<ChartBean> getReceivablesMon() {
	return receivablesMon;
}

public void setReceivablesMon(List<ChartBean> receivablesMon) {
	this.receivablesMon = receivablesMon;
}

public List<ChartBean> getReceivablesWeek() {
	return receivablesWeek;
}

public void setReceivablesWeek(List<ChartBean> receivablesWeek) {
	this.receivablesWeek = receivablesWeek;
}

	public List<ChartBean> getCustomerVolume() {
	return customerVolume;
}

public void setCustomerVolume(List<ChartBean> customerVolume) {
	this.customerVolume = customerVolume;
}

	public List<ChartBean> getCuslist() {
	return cuslist;
}

public void setCuslist(List<ChartBean> cuslist) {
	this.cuslist = cuslist;
}

	@Override
	public String getMessage() {
	return message;
}

@Override
public void setMessage(String message) {
	this.message = message;
}

	public int getCount() {
	return count;
}

public void setCount(int count) {
	this.count = count;
}

	public List<ScheduleMailLog> getScheduleMailLogList() {
		return scheduleMailLogList;
	}

	public void setScheduleMailLogList(List<ScheduleMailLog> scheduleMailLogList) {
		this.scheduleMailLogList = scheduleMailLogList;
	}

	public List<UserToDo> getUserToDoList() {
		return userToDoList;
	}

	public void setUserToDoList(List<UserToDo> userToDoList) {
		this.userToDoList = userToDoList;
	}

	public List<CsrDepartmentBean> getCsrDepartmentBeans() {
		return csrDepartmentBeans;
	}

	public void setCsrDepartmentBeans(List<CsrDepartmentBean> csrDepartmentBeans) {
		this.csrDepartmentBeans = csrDepartmentBeans;
	}

	public List<CsrDepartmentBean> getVesselNameList() {
		return vesselNameList;
	}

	public void setVesselNameList(List<CsrDepartmentBean> vesselNameList) {
		this.vesselNameList = vesselNameList;
	}

	public List<CsrDepartmentBean> getVoyageNameList() {
		return voyageNameList;
	}

	public void setVoyageNameList(List<CsrDepartmentBean> voyageNameList) {
		this.voyageNameList = voyageNameList;
	}

	public ChartBean getChartBean() {
		return chartBean;
	}

	public void setChartBean(ChartBean chartBean) {
		this.chartBean = chartBean;
	}

	public List<OperationDepartmentBean> getFlsPendingList() {
		return flsPendingList;
	}

	public void setFlsPendingList(List<OperationDepartmentBean> flsPendingList) {
		this.flsPendingList = flsPendingList;
	}

	public List<OperationDepartmentBean> getUnlockedPendingList() {
		return unlockedPendingList;
	}

	public void setUnlockedPendingList(List<OperationDepartmentBean> unlockedPendingList) {
		this.unlockedPendingList = unlockedPendingList;
	}

	public List<FinanceDepartmentBean> getPendingInvoiceList() {
		return pendingInvoiceList;
	}

	public void setPendingInvoiceList(List<FinanceDepartmentBean> pendingInvoiceList) {
		this.pendingInvoiceList = pendingInvoiceList;
	}

	public List<FinanceDepartmentBean> getPendingBlList() {
		return pendingBlList;
	}

	public void setPendingBlList(List<FinanceDepartmentBean> pendingBlList) {
		this.pendingBlList = pendingBlList;
	}

	public FinanceDepartmentBean getCreditNote() {
		return creditNote;
	}

	public void setCreditNote(FinanceDepartmentBean creditNote) {
		this.creditNote = creditNote;
	}

	public int getMailCount() {
		return mailCount;
	}

	public void setMailCount(int mailCount) {
		this.mailCount = mailCount;
	}

	public List<FinanceDepartmentBean> getBankBalanceList() {
		return bankBalanceList;
	}

	public void setBankBalanceList(List<FinanceDepartmentBean> bankBalanceList) {
		this.bankBalanceList = bankBalanceList;
	}

	public List<FinanceDepartmentBean> getCashBalanceList() {
		return cashBalanceList;
	}

	public void setCashBalanceList(List<FinanceDepartmentBean> cashBalanceList) {
		this.cashBalanceList = cashBalanceList;
	}

	public List<FinanceDepartmentBean> getAccPayableList() {
		return accPayableList;
	}

	public void setAccPayableList(List<FinanceDepartmentBean> accPayableList) {
		this.accPayableList = accPayableList;
	}

	public List<FinanceDepartmentBean> getAccRecievableList() {
		return accRecievableList;
	}

	public void setAccRecievableList(List<FinanceDepartmentBean> accRecievableList) {
		this.accRecievableList = accRecievableList;
	}

	public List<AccountsAgeWiseBean> getAccRecievables() {
		return accRecievables;
	}

	public void setAccRecievables(List<AccountsAgeWiseBean> accRecievables) {
		this.accRecievables = accRecievables;
	}

	public List<AccountsAgeWiseBean> getAccPayables() {
		return accPayables;
	}

	public void setAccPayables(List<AccountsAgeWiseBean> accPayables) {
		this.accPayables = accPayables;
	}

	public VesselUtilizationReport getUtilizationReport() {
		return utilizationReport;
	}

	public void setUtilizationReport(VesselUtilizationReport utilizationReport) {
		this.utilizationReport = utilizationReport;
	}

	public List<VesselUtilizationReport> getUtilizationReports() {
		return utilizationReports;
	}

	public void setUtilizationReports(List<VesselUtilizationReport> utilizationReports) {
		this.utilizationReports = utilizationReports;
	}

	public List<BunkerReportBean> getSupplierAmountList() {
		return supplierAmountList;
	}

	public void setSupplierAmountList(List<BunkerReportBean> supplierAmountList) {
		this.supplierAmountList = supplierAmountList;
	}

	public List<BunkerReportBean> getSupplierQuatityList() {
		return supplierQuatityList;
	}

	public void setSupplierQuatityList(List<BunkerReportBean> supplierQuatityList) {
		this.supplierQuatityList = supplierQuatityList;
	}

	public List<SelectivityBean> getVesselList() {
		return vesselList;
	}

	public void setVesselList(List<SelectivityBean> vesselList) {
		this.vesselList = vesselList;
	}

	public List<SelectivityBean> getVoyageList() {
		return voyageList;
	}

	public void setVoyageList(List<SelectivityBean> voyageList) {
		this.voyageList = voyageList;
	}

	public List<BunkerReportBean> getArrrivalList() {
		return arrrivalList;
	}

	public void setArrrivalList(List<BunkerReportBean> arrrivalList) {
		this.arrrivalList = arrrivalList;
	}

	public List<FinanceDepartmentBean> getInvoiceDelays() {
		return invoiceDelays;
	}

	public void setInvoiceDelays(List<FinanceDepartmentBean> invoiceDelays) {
		this.invoiceDelays = invoiceDelays;
	}

	public List<BunkerReportBean> getBunkerPendingList() {
		return bunkerPendingList;
	}

	public void setBunkerPendingList(List<BunkerReportBean> bunkerPendingList) {
		this.bunkerPendingList = bunkerPendingList;
	}

	public ChartBean getUnLockedCount() {
		return unLockedCount;
	}

	public void setUnLockedCount(ChartBean unLockedCount) {
		this.unLockedCount = unLockedCount;
	}

	public ChartBean getCorrectionAdviseCount() {
		return correctionAdviseCount;
	}

	public void setCorrectionAdviseCount(ChartBean correctionAdviseCount) {
		this.correctionAdviseCount = correctionAdviseCount;
	}

	public ChartBean getFlsApprovalDelays() {
		return flsApprovalDelays;
	}

	public void setFlsApprovalDelays(ChartBean flsApprovalDelays) {
		this.flsApprovalDelays = flsApprovalDelays;
	}

	public ChartBean getVesselDelay() {
		return vesselDelay;
	}

	public void setVesselDelay(ChartBean vesselDelay) {
		this.vesselDelay = vesselDelay;
	}

	public AdministratorBean getSummaryData() {
		return summaryData;
	}

	public void setSummaryData(AdministratorBean summaryData) {
		this.summaryData = summaryData;
	}

	public List<AdministratorBean> getWrpList() {
		return wrpList;
	}

	public void setWrpList(List<AdministratorBean> wrpList) {
		this.wrpList = wrpList;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<AdministratorBean> getCustomerDtl() {
		return customerDtl;
	}

	public void setCustomerDtl(List<AdministratorBean> customerDtl) {
		this.customerDtl = customerDtl;
	}

	public List<AdministratorBean> getVoyageCosting() {
		return voyageCosting;
	}

	public void setVoyageCosting(List<AdministratorBean> voyageCosting) {
		this.voyageCosting = voyageCosting;
	}

	public List<SelectivityBean> getCompanyList() {
		return companyList;
	}

	public void setCompanyList(List<SelectivityBean> companyList) {
		this.companyList = companyList;
	}

	public List<SelectivityBean> getServiceList() {
		return serviceList;
	}

	public void setServiceList(List<SelectivityBean> serviceList) {
		this.serviceList = serviceList;
	}

	public List<SelectivityBean> getApprovedVoyageList() {
		return approvedVoyageList;
	}

	public void setApprovedVoyageList(List<SelectivityBean> approvedVoyageList) {
		this.approvedVoyageList = approvedVoyageList;
	}

	public List<OperationDepartmentBean> getApprovedLoadingWithVarianceList() {
		return approvedLoadingWithVarianceList;
	}

	public void setApprovedLoadingWithVarianceList(List<OperationDepartmentBean> approvedLoadingWithVarianceList) {
		this.approvedLoadingWithVarianceList = approvedLoadingWithVarianceList;
	}

	public Integer getLogCount() {
		return LogCount;
	}

	public void setLogCount(Integer logCount) {
		LogCount = logCount;
	}

	public List<PurchaseInvoiceListBean> getObjPuInvHdrLstBean() {
		return objPuInvHdrLstBean;
	}

	public void setObjPuInvHdrLstBean(List<PurchaseInvoiceListBean> objPuInvHdrLstBean) {
		this.objPuInvHdrLstBean = objPuInvHdrLstBean;
	}

	public List<TransModifyBean> getTransModifyBean() {
		return transModifyBean;
	}

	public void setTransModifyBean(List<TransModifyBean> transModifyBean) {
		this.transModifyBean = transModifyBean;
	}

	public List<BookingRequest> getBookingRequestList() {
		return bookingRequestList;
	}

	public void setBookingRequestList(List<BookingRequest> bookingRequestList) {
		this.bookingRequestList = bookingRequestList;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public String getRemarks() {
		return remarks;
	}

	public void setRemarks(String remarks) {
		this.remarks = remarks;
	}

	public Double getWeightagePercentage() {
		return weightagePercentage;
	}

	public void setWeightagePercentage(Double weightagePercentage) {
		this.weightagePercentage = weightagePercentage;
	}

	public List<DGstatisticsBean> getTdrCompletionStats() {
		return tdrCompletionStats;
	}

	public void setTdrCompletionStats(List<DGstatisticsBean> tdrCompletionStats) {
		this.tdrCompletionStats = tdrCompletionStats;
	}

	public double getPercentage() {
		return percentage;
	}

	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}

	public String getPersonId() {
		return personId;
	}

	public void setPersonId(String personId) {
		this.personId = personId;
	}

	public String getVoyageClosingDelayReason() {
		return voyageClosingDelayReason;
	}

	public void setVoyageClosingDelayReason(String voyageClosingDelayReason) {
		this.voyageClosingDelayReason = voyageClosingDelayReason;
	}

	public int getMonth() {
		return month;
	}

	public void setMonth(int month) {
		this.month = month;
	}

	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}
	


	private List<TdrPendingSailingBean> tdrPendingSailings;

	public List<TdrPendingSailingBean> getTdrPendingSailings() {
		return tdrPendingSailings;
	}

	public void setTdrPendingSailings(List<TdrPendingSailingBean> tdrPendingSailings) {
		this.tdrPendingSailings = tdrPendingSailings;
	}

}
