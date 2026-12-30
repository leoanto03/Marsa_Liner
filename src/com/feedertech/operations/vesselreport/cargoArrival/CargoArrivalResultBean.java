package com.feedertech.operations.vesselreport.cargoArrival;

import java.util.List;

import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class CargoArrivalResultBean extends BasicResultBean {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private List<SelectivityBean> vesselList;

	private List<SelectivityBean> voyageList;

	private List<SelectivityBean> portList;
	
	private List<SelectivityBean> portISOList;

	private List<Integer> containerList;

	private CargoArrivalReportBean cargoArrivalReportBean;

	private CargoAriivalReportBeanDtl cargoAriivalReportBeanDtl;

	private List<CargoAriivalReportBeanDtl> lCargoAriivalReportBeanDtl;

	private boolean check;

	public List<CargoAriivalReportBeanDtl> getlCargoAriivalReportBeanDtl() {
		return lCargoAriivalReportBeanDtl;
	}

	public void setlCargoAriivalReportBeanDtl(List<CargoAriivalReportBeanDtl> lCargoAriivalReportBeanDtl) {
		this.lCargoAriivalReportBeanDtl = lCargoAriivalReportBeanDtl;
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

	public List<SelectivityBean> getPortList() {
		return portList;
	}

	public void setPortList(List<SelectivityBean> portList) {
		this.portList = portList;
	}

	public List<Integer> getContainerList() {
		return containerList;
	}

	public void setContainerList(List<Integer> containerList) {
		this.containerList = containerList;
	}

	public CargoArrivalReportBean getCargoArrivalReportBean() {
		return cargoArrivalReportBean;
	}

	public void setCargoArrivalReportBean(CargoArrivalReportBean cargoArrivalReportBean) {
		this.cargoArrivalReportBean = cargoArrivalReportBean;
	}

	public CargoAriivalReportBeanDtl getCargoAriivalReportBeanDtl() {
		return cargoAriivalReportBeanDtl;
	}

	public void setCargoAriivalReportBeanDtl(CargoAriivalReportBeanDtl cargoAriivalReportBeanDtl) {
		this.cargoAriivalReportBeanDtl = cargoAriivalReportBeanDtl;
	}

	public boolean isCheck() {
		return check;
	}

	public void setCheck(boolean check) {
		this.check = check;
	}

	public List<SelectivityBean> getPortISOList() {
		return portISOList;
	}

	public void setPortISOList(List<SelectivityBean> portISOList) {
		this.portISOList = portISOList;
	}

}
