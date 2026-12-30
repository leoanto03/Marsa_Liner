package com.feedertech.commercial.piapproval;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class PIApprovalResultBean extends BasicResultBean implements Serializable {
	
private PIApprovalBean piApprovalBean;
private List<PIApprovalBean> lPIApprovalBean;
private List<PIApprovalDtlBean> lPIApproveDtlBean;
private List<PIApprovalDtlBean> approvedList;

private double totPIPremium;
private double totalTotPIPremium;
private double totAdjustment;
private double totFDD;
private double totalPIFDD;

private String message;
private boolean success;

public double getTotPIPremium() {
	return totPIPremium;
}
public void setTotPIPremium(double totPIPremium) {
	this.totPIPremium = totPIPremium;
}
public double getTotalTotPIPremium() {
	return totalTotPIPremium;
}
public void setTotalTotPIPremium(double totalTotPIPremium) {
	this.totalTotPIPremium = totalTotPIPremium;
}
public double getTotAdjustment() {
	return totAdjustment;
}
public void setTotAdjustment(double totAdjustment) {
	this.totAdjustment = totAdjustment;
}
public double getTotFDD() {
	return totFDD;
}
public void setTotFDD(double totFDD) {
	this.totFDD = totFDD;
}
public double getTotalPIFDD() {
	return totalPIFDD;
}
public void setTotalPIFDD(double totalPIFDD) {
	this.totalPIFDD = totalPIFDD;
}
public PIApprovalBean getPiApprovalBean() {
	return piApprovalBean;
}
public void setPiApprovalBean(PIApprovalBean piApprovalBean) {
	this.piApprovalBean = piApprovalBean;
}
public List<PIApprovalBean> getlPIApprovalBean() {
	return lPIApprovalBean;
}
public void setlPIApprovalBean(List<PIApprovalBean> lPIApprovalBean) {
	this.lPIApprovalBean = lPIApprovalBean;
}
public List<PIApprovalDtlBean> getlPIApproveDtlBean() {
	return lPIApproveDtlBean;
}
public void setlPIApproveDtlBean(List<PIApprovalDtlBean> lPIApproveDtlBean) {
	this.lPIApproveDtlBean = lPIApproveDtlBean;
}
@Override
public String getMessage() {
	return message;
}
@Override
public void setMessage(String message) {
	this.message = message;
}
@Override
public boolean isSuccess() {
	return success;
}
@Override
public void setSuccess(boolean success) {
	this.success = success;
}
public List<PIApprovalDtlBean> getApprovedList() {
	return approvedList;
}
public void setApprovedList(List<PIApprovalDtlBean> approvedList) {
	this.approvedList = approvedList;
}


}
