package com.feedertech.operations.vesselreport.cargoArrival;

import java.util.List;

import com.feedertech.finance.invoice.SlotMessageDtlBean;
import com.feedertech.operations.loading.finalloadingsummary.LoadingSummaryContainerBean;

public interface CargoArrivalDao {

	public CargoArrivalResultBean getVesselList();

	public CargoArrivalResultBean getVoyageList(String vesselCode);

	public CargoArrivalResultBean getPortList(String voyageId);

	public CargoArrivalResultBean viewArrivalNotice(CargoArrivalReportBean cargoArrivalReportBean);

	public List<CargoAriivalReportBeanDtl> getviewcargoArrival(CargoArrivalReportBean cargoArrivalReportBean);

	public CargoAriivalReportBeanDtl getmloviewHeadings(String book_dtl_id, String voyage, String vessel, String port, String locationid);

	public List<SlotMessageDtlBean> getslotmsghdr(String voyage, String mloName, CargoAriivalReportBeanDtl userArrivalNotice);

	public List<CargoAriivalReportBeanDtl> getviewcargoArrivalDetLoading(CargoArrivalReportBean cargoArrivalReportBean);

	public int getCount(CargoArrivalReportBean cargoArrivalReportBean);

	public List<LoadingSummaryContainerBean> getViewLoadingSummaryDetails(String voyage,String subSlot);


}
