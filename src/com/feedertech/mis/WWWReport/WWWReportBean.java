package com.feedertech.mis.WWWReport;

import java.util.List;

public class WWWReportBean {
	/* report */
	//voyage
    private String voyageNo;
	private String voyageBy;
	private String voyageDt;
	//booking
	private String bookingNo;
	private String bookingCreatedBy;
	private String bookingCreatedDt;
	//loading
	private String loadedNo;
	private String loadedBy;
	private String loadedDate;
	//quotation
	private String quotationNo;
	private String quotationDt;
	private String quotationCreatedBy;
	//invoice
	private String invoiceNo;
	private String invoiceDt;
	private String invoiceby;
	//revenue
	private String rccDate;
	private String rccCreatedBy;
	//bankReceipt
	private String voucherNo;
	private String voucherDt;	
	private String voucherBy;
	//estimate
	private String estimateApprovedBy;
	private String estimateApprovedOn;
	//dep report
	private String firstPortBy;
	private String firstPortDate;
	
	private String lastPortBy;
	private String lastPortDate;
	//soa sent
	private String soaBy;
	private String soaDate;
	private String sailingDate;
	private String userId;
	private String key;
	private List<WWWReportBean> wwwReportList;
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

	private String Id;
	private String text;
	
	public String getVoyageNo() {
		return voyageNo;
	}
	public void setVoyageNo(String voyageNo) {
		this.voyageNo = voyageNo;
	}
	public String getVoyageBy() {
		return voyageBy;
	}
	public void setVoyageBy(String voyageBy) {
		this.voyageBy = voyageBy;
	}
	public String getVoyageDt() {
		return voyageDt;
	}
	public void setVoyageDt(String voyageDt) {
		this.voyageDt = voyageDt;
	}
	public String getBookingNo() {
		return bookingNo;
	}
	public void setBookingNo(String bookingNo) {
		this.bookingNo = bookingNo;
	}
	public String getBookingCreatedBy() {
		return bookingCreatedBy;
	}
	public void setBookingCreatedBy(String bookingCreatedBy) {
		this.bookingCreatedBy = bookingCreatedBy;
	}
	public String getBookingCreatedDt() {
		return bookingCreatedDt;
	}
	public void setBookingCreatedDt(String bookingCreatedDt) {
		this.bookingCreatedDt = bookingCreatedDt;
	}
	public String getLoadedNo() {
		return loadedNo;
	}
	public void setLoadedNo(String loadedNo) {
		this.loadedNo = loadedNo;
	}
	public String getLoadedBy() {
		return loadedBy;
	}
	public void setLoadedBy(String loadedBy) {
		this.loadedBy = loadedBy;
	}
	public String getLoadedDate() {
		return loadedDate;
	}
	public void setLoadedDate(String loadedDate) {
		this.loadedDate = loadedDate;
	}
	public String getQuotationNo() {
		return quotationNo;
	}
	public void setQuotationNo(String quotationNo) {
		this.quotationNo = quotationNo;
	}
	public String getQuotationDt() {
		return quotationDt;
	}
	public void setQuotationDt(String quotationDt) {
		this.quotationDt = quotationDt;
	}
	public String getQuotationCreatedBy() {
		return quotationCreatedBy;
	}
	public void setQuotationCreatedBy(String quotationCreatedBy) {
		this.quotationCreatedBy = quotationCreatedBy;
	}
	public String getInvoiceDt() {
		return invoiceDt;
	}
	public void setInvoiceDt(String invoiceDt) {
		this.invoiceDt = invoiceDt;
	}
	public String getInvoiceby() {
		return invoiceby;
	}
	public void setInvoiceby(String invoiceby) {
		this.invoiceby = invoiceby;
	}
	public String getRccDate() {
		return rccDate;
	}
	public void setRccDate(String rccDate) {
		this.rccDate = rccDate;
	}
	public String getRccCreatedBy() {
		return rccCreatedBy;
	}
	public void setRccCreatedBy(String rccCreatedBy) {
		this.rccCreatedBy = rccCreatedBy;
	}
	public String getVoucherNo() {
		return voucherNo;
	}
	public void setVoucherNo(String voucherNo) {
		this.voucherNo = voucherNo;
	}
	public String getVoucherDt() {
		return voucherDt;
	}
	public void setVoucherDt(String voucherDt) {
		this.voucherDt = voucherDt;
	}
	public String getEstimateApprovedBy() {
		return estimateApprovedBy;
	}
	public void setEstimateApprovedBy(String estimateApprovedBy) {
		this.estimateApprovedBy = estimateApprovedBy;
	}
	public String getEstimateApprovedOn() {
		return estimateApprovedOn;
	}
	public void setEstimateApprovedOn(String estimateApprovedOn) {
		this.estimateApprovedOn = estimateApprovedOn;
	}
	public String getFirstPortBy() {
		return firstPortBy;
	}
	public void setFirstPortBy(String firstPortBy) {
		this.firstPortBy = firstPortBy;
	}
	public String getFirstPortDate() {
		return firstPortDate;
	}
	public void setFirstPortDate(String firstPortDate) {
		this.firstPortDate = firstPortDate;
	}
	public String getLastPortBy() {
		return lastPortBy;
	}
	public void setLastPortBy(String lastPortBy) {
		this.lastPortBy = lastPortBy;
	}
	public String getLastPortDate() {
		return lastPortDate;
	}
	public void setLastPortDate(String lastPortDate) {
		this.lastPortDate = lastPortDate;
	}
	public String getSoaBy() {
		return soaBy;
	}
	public void setSoaBy(String soaBy) {
		this.soaBy = soaBy;
	}
	public String getSoaDate() {
		return soaDate;
	}
	public void setSoaDate(String soaDate) {
		this.soaDate = soaDate;
	}

	/*report*/
	private String task;
	private String empId;
	public List ltask;
	private String fromDate;
	private String toDate;
	private String task1id;
	private String task2id;
	private int days;
	
	//NEW
	private String	fromtask;
	private int voyage;
	private int booking;
	private int loading;
	private int quotation  ;
	private int invoice;
	private int revenue;
	private int departure;
	private int bank ;
	private int soa;
	private int  estimation;
	
	public String getFromtask() {
		return fromtask;
	}
	public void setFromtask(String fromtask) {
		this.fromtask = fromtask;
	}
	public int getVoyage() {
		return voyage;
	}
	public void setVoyage(int voyage) {
		this.voyage = voyage;
	}
	public int getBooking() {
		return booking;
	}
	public void setBooking(int booking) {
		this.booking = booking;
	}
	public int getLoading() {
		return loading;
	}
	public void setLoading(int loading) {
		this.loading = loading;
	}
	public int getQuotation() {
		return quotation;
	}
	public void setQuotation(int quotation) {
		this.quotation = quotation;
	}
	public int getInvoice() {
		return invoice;
	}
	public void setInvoice(int invoice) {
		this.invoice = invoice;
	}
	public int getRevenue() {
		return revenue;
	}
	public void setRevenue(int revenue) {
		this.revenue = revenue;
	}
	public int getDeparture() {
		return departure;
	}
	public void setDeparture(int departure) {
		this.departure = departure;
	}
	public int getBank() {
		return bank;
	}
	public void setBank(int bank) {
		this.bank = bank;
	}
	public int getSoa() {
		return soa;
	}
	public void setSoa(int soa) {
		this.soa = soa;
	}
	public int getEstimation() {
		return estimation;
	}
	public void setEstimation(int estimation) {
		this.estimation = estimation;
	}

	public String getTask() {
		return task;
	}
	public void setTask(String task) {
		this.task = task;
	}
	public String getEmpId() {
		return empId;
	}
	public void setEmpId(String empId) {
		this.empId = empId;
	}
	public List getLtask() {
		return ltask;
	}
	public void setLtask(List ltask) {
		this.ltask = ltask;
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
	public String getTask1id() {
		return task1id;
	}
	public void setTask1id(String task1id) {
		this.task1id = task1id;
	}
	public String getTask2id() {
		return task2id;
	}
	public void setTask2id(String task2id) {
		this.task2id = task2id;
	}
	public int getDays() {
		return days;
	}
	public void setDays(int days) {
		this.days = days;
	}
	public String getSailingDate() {
		return sailingDate;
	}
	public void setSailingDate(String sailingDate) {
		this.sailingDate = sailingDate;
	}
	public String getInvoiceNo() {
		return invoiceNo;
	}
	public void setInvoiceNo(String invoiceNo) {
		this.invoiceNo = invoiceNo;
	}
	public String getVoucherBy() {
		return voucherBy;
	}
	public void setVoucherBy(String voucherBy) {
		this.voucherBy = voucherBy;
	}
	public String getUserId() {
		return userId;
	}
	public void setUserId(String userId) {
		this.userId = userId;
	}
	public String getKey() {
		return key;
	}
	public void setKey(String key) {
		this.key = key;
	}
	public List<WWWReportBean> getWwwReportList() {
		return wwwReportList;
	}
	public void setWwwReportList(List<WWWReportBean> wwwReportList) {
		this.wwwReportList = wwwReportList;
	}

	

	

}
