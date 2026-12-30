package com.feedertech.operations.vesselreport.cargoArrival;

import java.util.List;

public interface CargoArrivalService {

	public CargoArrivalResultBean getVesselList();

	public CargoArrivalResultBean getVoyageList(String vesselCode);

	public CargoArrivalResultBean getPortList(String voyageId);

	public CargoArrivalResultBean viewArrivalNotice(CargoArrivalReportBean cargoArrivalReportBean);

	public List<CargoAriivalReportBeanDtl> getviewcargoArrival(CargoArrivalReportBean cargoArrivalReportBean);

	public boolean bulkMail(CargoArrivalReportBean cargoArrivalReportBean, String imgPath, String path);
	
	public boolean UnsubscribebulkMail(CargoArrivalReportBean cargoArrivalReportBean, String imgPath, String path);

	public List<CargoAriivalReportBeanDtl> getviewcargoArrivalDetLoading(CargoArrivalReportBean cargoArrivalReportBean);

	public int getCount(CargoArrivalReportBean cargoArrivalReportBean);

	public boolean sendMailJea(CargoArrivalReportBean cargoArrivalReportBean, String exportFilesPath);


}
