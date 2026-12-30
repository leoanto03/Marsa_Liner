package com.feedertech.salesmktg.reports.loadingavgreport;

import java.util.Comparator;
import java.util.List;

public class LoadingAvgReportMonthBean implements Comparator<LoadingAvgReportMonthBean> {
private String customerName;
private double mon1;
private double mon2;
private double mon3;
private double mon4;
private double mon5;
private double mon6;
private double mon7;
private double mon8;
private double mon9;
private double mon10;
private double totalTeus;
private double totalWeight;

private double totWeight;
private double avgWeight;
private double wgtPerTeu;
  

List<Double> weeklist;

 LoadingAvgReportMonthBean(){
	
}

public String getCustomerName() {
	return customerName;
}
public void setCustomerName(String customerName) {
	this.customerName = customerName;
}
public double getMon1() {
	return mon1;
}
public void setMon1(double mon1) {
	this.mon1 = mon1;
}
public double getMon2() {
	return mon2;
}
public void setMon2(double mon2) {
	this.mon2 = mon2;
}
public double getMon3() {
	return mon3;
}
public void setMon3(double mon3) {
	this.mon3 = mon3;
}
public double getMon4() {
	return mon4;
}
public void setMon4(double mon4) {
	this.mon4 = mon4;
}
public double getMon5() {
	return mon5;
}
public void setMon5(double mon5) {
	this.mon5 = mon5;
}
public double getMon6() {
	return mon6;
}
public void setMon6(double mon6) {
	this.mon6 = mon6;
}
public double getMon7() {
	return mon7;
}
public void setMon7(double mon7) {
	this.mon7 = mon7;
}
public double getMon8() {
	return mon8;
}
public void setMon8(double mon8) {
	this.mon8 = mon8;
}
public double getMon9() {
	return mon9;
}
public void setMon9(double mon9) {
	this.mon9 = mon9;
}
public double getMon10() {
	return mon10;
}
public void setMon10(double mon10) {
	this.mon10 = mon10;
}
public double getTotalTeus() {
	return totalTeus;
}
public void setTotalTeus(double totalTeus) {
	this.totalTeus = totalTeus;
}
public double getTotalWeight() {
	return totalWeight;
}
public void setTotalWeight(double totalWeight) {
	this.totalWeight = totalWeight;
}

public double getAvgWeight() {
	return avgWeight;
}

public void setAvgWeight(double avgWeight) {
	this.avgWeight = avgWeight;
}
public double getWgtPerTeu() {
	return wgtPerTeu;
}

public void setWgtPerTeu(double wgtPerTeu) {
	this.wgtPerTeu = wgtPerTeu;
}

public List<Double> getWeeklist() {
	return weeklist;
}

public void setWeeklist(List<Double> weeklist) {
	this.weeklist = weeklist;
}

public double getTotWeight() {
	return totWeight;
}

public void setTotWeight(double totWeight) {
	this.totWeight = totWeight;
}

@Override
public int compare(LoadingAvgReportMonthBean obj1, LoadingAvgReportMonthBean obj2)
{
    double avg=  obj2.getMon6()-obj1.getMon6() ;
    if(avg > 0) return 1;
    if(avg < 0) return -1;
    return 0;
}
public static class OrderByLastWeek implements Comparator<LoadingAvgReportMonthBean> {

    @Override
    public int compare(LoadingAvgReportMonthBean obj1, LoadingAvgReportMonthBean obj2) {
    	 double avg=  obj2.getMon8()-obj1.getMon8() ;
    	    if(avg > 0) return 1;
    	    if(avg < 0) return -1;
    	    return 0;
    }
}



}
