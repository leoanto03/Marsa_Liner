package com.feedertech.salesmktg.bkgreport;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class BookingReportResultBean extends BasicResultBean implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<BookingReportPortBean> headerList;
	private List<BookingReportPortBean> robHeaderList;
	private List<BookingReportDTOBean> lsBookingReport;
	private int totalMlo;
	
	

	public static long getSerialversionuid() {
		return serialVersionUID;
	}



	public List<BookingReportPortBean> getHeaderList() {
		return headerList;
	}



	public void setHeaderList(List<BookingReportPortBean> headerList) {
		this.headerList = headerList;
	}

	
	public List<BookingReportPortBean> getRobHeaderList() {
		return robHeaderList;
	}


	public void setRobHeaderList(List<BookingReportPortBean> robHeaderList) {
		this.robHeaderList = robHeaderList;
	}



	public List<BookingReportDTOBean> getLsBookingReport() {
		return lsBookingReport;
	}



	public void setLsBookingReport(List<BookingReportDTOBean> lsBookingReport) {
		this.lsBookingReport = lsBookingReport;
	}



	public int getTotalMlo() {
		return totalMlo;
	}



	public void setTotalMlo(int totalMlo) {
		this.totalMlo = totalMlo;
	}
	

	

}
