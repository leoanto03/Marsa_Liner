package com.feedertech.operation.report.schedulesimulator;

import java.util.List;



public class ScheduleSimulatorResultBean {

	private String message="";
	private List<ScheduleSimulatorBean> searchList;
	private List<ScheduleSimulatorCurBean> profamaList;
	private List<ScheduleSimulatorBean> searchList1;
	private List<ScheduleSimulatorCurBean> profamaList1;
	private List<ScheduleSimulatorvesselconBean> getvesselconsumption;
	private List<TimezoneBean> Timezone;
	public List<ScheduleSimulatorBean> getSearchList1() {
		return searchList1;
	}

	public void setSearchList1(List<ScheduleSimulatorBean> searchList1) {
		this.searchList1 = searchList1;
	}

	public List<ScheduleSimulatorCurBean> getProfamaList1() {
		return profamaList1;
	}

	public void setProfamaList1(List<ScheduleSimulatorCurBean> profamaList1) {
		this.profamaList1 = profamaList1;
	}

	private  List<ScheduleSimulatorBean> schduleBean;
	private boolean success;
	
	private boolean check;

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public List<ScheduleSimulatorBean> getSearchList() {
		return searchList;
	}

	public void setSearchList(List<ScheduleSimulatorBean> searchList) {
		this.searchList = searchList;
	}

	public boolean isSuccess() {
		return success;
	}

	public void setSuccess(boolean success) {
		this.success = success;
	}

	public boolean isCheck() {
		return check;
	}

	public void setCheck(boolean check) {
		this.check = check;
	}

	public List<ScheduleSimulatorCurBean> getProfamaList() {
		return profamaList;
	}

	public void setProfamaList(List<ScheduleSimulatorCurBean> profamaList) {
		this.profamaList = profamaList;
	}

    private double totalPortStay;
    private double totalideltime;
    private double totalmoves;
    private double totalberth;
    private double totalbuffertime;
    private double totaldistance;
    private double totalProformaport;
    private double totalPlannedport;
    
    private double totalPortStay1;
    private double totalideltime1;
    private double totalmoves1;
    private double totalberth1;
    private double totalbuffertime1;
    private double totaldistance1;
    private double totalProformaport1;
    private double totalPlannedport1;
    private double totalPlannedfuel1;
    private double totalProformafuel1;
    private double totalEstimatedadditional1;
    private double totalEstimatedfuelcost1;
    private double totalProformafuel;
    private double totalPlannedfuel;
    private double totalEstimatedadditional;
    
    
    
    private double totalPortStay2;
    private double totalideltime2;
    private double totalmoves2;
    private double totalberth2;
    private double totalbuffertime2;
    private double totaldistance2;
    private double totalProformaport2;
    private double totalPlannedport2;
    private double totalPlannedfuel2;
    private double totalProformafuel2;
    private double totalEstimatedadditional2;
    private double totalEstimatedfuelcost2;
    
    
    public double getTotalPortStay2() {
		return totalPortStay2;
	}

	public void setTotalPortStay2(double totalPortStay2) {
		this.totalPortStay2 = totalPortStay2;
	}

	public double getTotalideltime2() {
		return totalideltime2;
	}

	public void setTotalideltime2(double totalideltime2) {
		this.totalideltime2 = totalideltime2;
	}

	public double getTotalmoves2() {
		return totalmoves2;
	}

	public void setTotalmoves2(double totalmoves2) {
		this.totalmoves2 = totalmoves2;
	}

	public double getTotalberth2() {
		return totalberth2;
	}

	public void setTotalberth2(double totalberth2) {
		this.totalberth2 = totalberth2;
	}

	public double getTotalbuffertime2() {
		return totalbuffertime2;
	}

	public void setTotalbuffertime2(double totalbuffertime2) {
		this.totalbuffertime2 = totalbuffertime2;
	}

	public double getTotaldistance2() {
		return totaldistance2;
	}

	public void setTotaldistance2(double totaldistance2) {
		this.totaldistance2 = totaldistance2;
	}

	public double getTotalProformaport2() {
		return totalProformaport2;
	}

	public void setTotalProformaport2(double totalProformaport2) {
		this.totalProformaport2 = totalProformaport2;
	}

	public double getTotalPlannedport2() {
		return totalPlannedport2;
	}

	public void setTotalPlannedport2(double totalPlannedport2) {
		this.totalPlannedport2 = totalPlannedport2;
	}

	public double getTotalPlannedfuel2() {
		return totalPlannedfuel2;
	}

	public void setTotalPlannedfuel2(double totalPlannedfuel2) {
		this.totalPlannedfuel2 = totalPlannedfuel2;
	}

	public double getTotalProformafuel2() {
		return totalProformafuel2;
	}

	public void setTotalProformafuel2(double totalProformafuel2) {
		this.totalProformafuel2 = totalProformafuel2;
	}

	public double getTotalEstimatedadditional2() {
		return totalEstimatedadditional2;
	}

	public void setTotalEstimatedadditional2(double totalEstimatedadditional2) {
		this.totalEstimatedadditional2 = totalEstimatedadditional2;
	}

	public double getTotalEstimatedfuelcost2() {
		return totalEstimatedfuelcost2;
	}

	public void setTotalEstimatedfuelcost2(double totalEstimatedfuelcost2) {
		this.totalEstimatedfuelcost2 = totalEstimatedfuelcost2;
	}

	private double averageProformaport1;
    private double averagePlannedport1;
    
    private double averageProformaport;
    private double averagePlannedport;
    
    private double averageProformaport2;
    private double averagePlannedport2;
     

	public double getTotalPlannedfuel() {
		return totalPlannedfuel;
	}

	public void setTotalPlannedfuel(double totalPlannedfuel) {
		this.totalPlannedfuel = totalPlannedfuel;
	}

	public double getTotalEstimatedadditional() {
		return totalEstimatedadditional;
	}

	public void setTotalEstimatedadditional(double totalEstimatedadditional) {
		this.totalEstimatedadditional = totalEstimatedadditional;
	}

	public double getTotalPlannedfuel1() {
		return totalPlannedfuel1;
	}

	public void setTotalPlannedfuel1(double totalPlannedfuel1) {
		this.totalPlannedfuel1 = totalPlannedfuel1;
	}

	public double getTotalProformafuel1() {
		return totalProformafuel1;
	}

	public void setTotalProformafuel1(double totalProformafuel1) {
		this.totalProformafuel1 = totalProformafuel1;
	}

	public double getTotalEstimatedadditional1() {
		return totalEstimatedadditional1;
	}

	public void setTotalEstimatedadditional1(double totalEstimatedadditional1) {
		this.totalEstimatedadditional1 = totalEstimatedadditional1;
	}

	public double getTotalEstimatedfuelcost1() {
		return totalEstimatedfuelcost1;
	}

	public void setTotalEstimatedfuelcost1(double totalEstimatedfuelcost1) {
		this.totalEstimatedfuelcost1 = totalEstimatedfuelcost1;
	}

	public double getTotalPortStay1() {
		return totalPortStay1;
	}

	public void setTotalPortStay1(double totalPortStay1) {
		this.totalPortStay1 = totalPortStay1;
	}

	public double getTotalideltime1() {
		return totalideltime1;
	}

	public void setTotalideltime1(double totalideltime1) {
		this.totalideltime1 = totalideltime1;
	}

	public double getTotalmoves1() {
		return totalmoves1;
	}

	public void setTotalmoves1(double totalmoves1) {
		this.totalmoves1 = totalmoves1;
	}

	public double getTotalberth1() {
		return totalberth1;
	}

	public void setTotalberth1(double totalberth1) {
		this.totalberth1 = totalberth1;
	}

	public double getTotalbuffertime1() {
		return totalbuffertime1;
	}

	public void setTotalbuffertime1(double totalbuffertime1) {
		this.totalbuffertime1 = totalbuffertime1;
	}

	public double getTotaldistance1() {
		return totaldistance1;
	}

	public void setTotaldistance1(double totaldistance1) {
		this.totaldistance1 = totaldistance1;
	}

	public double getTotalProformaport1() {
		return totalProformaport1;
	}

	public void setTotalProformaport1(double totalProformaport1) {
		this.totalProformaport1 = totalProformaport1;
	}

	public double getTotalPlannedport1() {
		return totalPlannedport1;
	}

	public void setTotalPlannedport1(double totalPlannedport1) {
		this.totalPlannedport1 = totalPlannedport1;
	}

	public double getTotalPortStay() {
		return totalPortStay;
	}

	public void setTotalPortStay(double totalPortStay) {
		this.totalPortStay = totalPortStay;
	}

	public double getTotalideltime() {
		return totalideltime;
	}

	public void setTotalideltime(double totalideltime) {
		this.totalideltime = totalideltime;
	}

	public double getTotalmoves() {
		return totalmoves;
	}

	public void setTotalmoves(double totalmoves) {
		this.totalmoves = totalmoves;
	}

	public double getTotalberth() {
		return totalberth;
	}

	public void setTotalberth(double totalberth) {
		this.totalberth = totalberth;
	}

	public double getTotalbuffertime() {
		return totalbuffertime;
	}

	public void setTotalbuffertime(double totalbuffertime) {
		this.totalbuffertime = totalbuffertime;
	}

	public double getTotaldistance() {
		return totaldistance;
	}

	public void setTotaldistance(double totaldistance) {
		this.totaldistance = totaldistance;
	}

	public double getTotalProformaport() {
		return totalProformaport;
	}

	public void setTotalProformaport(double totalProformaport) {
		this.totalProformaport = totalProformaport;
	}

	public double getTotalPlannedport() {
		return totalPlannedport;
	}

	public void setTotalPlannedport(double totalPlannedport) {
		this.totalPlannedport = totalPlannedport;
	}

	public double getTotalProformafuel() {
		return totalProformafuel;
	}

	public void setTotalProformafuel(double totalProformafuel) {
		this.totalProformafuel = totalProformafuel;
	}

	public List<ScheduleSimulatorBean> getSchduleBean() {
		return schduleBean;
	}

	public void setSchduleBean(List<ScheduleSimulatorBean> schduleBean) {
		this.schduleBean = schduleBean;
	}

	public List<ScheduleSimulatorvesselconBean> getGetvesselconsumption() {
		return getvesselconsumption;
	}

	public void setGetvesselconsumption(List<ScheduleSimulatorvesselconBean> getvesselconsumption) {
		this.getvesselconsumption = getvesselconsumption;
	}

	public double getAveragePlannedport1() {
		return averagePlannedport1;
	}

	public void setAveragePlannedport1(double averagePlannedport1) {
		this.averagePlannedport1 = averagePlannedport1;
	}

	public double getAverageProformaport1() {
		return averageProformaport1;
	}

	public void setAverageProformaport1(double averageProformaport1) {
		this.averageProformaport1 = averageProformaport1;
	}

	public double getAveragePlannedport() {
		return averagePlannedport;
	}

	public void setAveragePlannedport(double averagePlannedport) {
		this.averagePlannedport = averagePlannedport;
	}

	public double getAverageProformaport() {
		return averageProformaport;
	}

	public void setAverageProformaport(double averageProformaport) {
		this.averageProformaport = averageProformaport;
	}

	public List<TimezoneBean> getTimezone() {
		return Timezone;
	}

	public void setTimezone(List<TimezoneBean> timezone) {
		Timezone = timezone;
	}

	public double getAverageProformaport2() {
		return averageProformaport2;
	}

	public void setAverageProformaport2(double averageProformaport2) {
		this.averageProformaport2 = averageProformaport2;
	}

	public double getAveragePlannedport2() {
		return averagePlannedport2;
	}

	public void setAveragePlannedport2(double averagePlannedport2) {
		this.averagePlannedport2 = averagePlannedport2;
	}


	
}
