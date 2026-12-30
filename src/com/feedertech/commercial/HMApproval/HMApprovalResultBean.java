package com.feedertech.commercial.HMApproval;

import java.io.Serializable;
import java.util.List;

import com.feedertech.common.util.BasicResultBean;

public class HMApprovalResultBean extends BasicResultBean implements Serializable {
	private List<HMApproval> lhmApproval ;
	private List<HMApprovalDtlBean> hmIVList;
	private List<HMApprovalDtlBean> hmWarRiskList;
	private String totalValue;
	private String totalIncValue;
	private String totPremValue;
	private String totPremIValue;
	private String totIssuanceFee;
	private String totPreIssuanceFee;
	private String totPremWarRisk;
	private String totPremIssuWarRisk;
	private String totWar;
	private String grandTot;
	private String vesselName;
	
	private String totalHMDtlAmt;
	private String totalWARDtlAmt;
	
	private String message;
	private boolean success;

	public String getTotalValue() {
		return totalValue;
	}

	public void setTotalValue(String totalValue) {
		this.totalValue = totalValue;
	}

	public String getTotalIncValue() {
		return totalIncValue;
	}

	public void setTotalIncValue(String totalIncValue) {
		this.totalIncValue = totalIncValue;
	}

	public String getTotPremValue() {
		return totPremValue;
	}

	public void setTotPremValue(String totPremValue) {
		this.totPremValue = totPremValue;
	}

	public String getTotPremIValue() {
		return totPremIValue;
	}

	public void setTotPremIValue(String totPremIValue) {
		this.totPremIValue = totPremIValue;
	}

	public String getTotIssuanceFee() {
		return totIssuanceFee;
	}

	public void setTotIssuanceFee(String totIssuanceFee) {
		this.totIssuanceFee = totIssuanceFee;
	}

	public String getTotPreIssuanceFee() {
		return totPreIssuanceFee;
	}

	public void setTotPreIssuanceFee(String totPreIssuanceFee) {
		this.totPreIssuanceFee = totPreIssuanceFee;
	}

	public String getTotPremWarRisk() {
		return totPremWarRisk;
	}

	public void setTotPremWarRisk(String totPremWarRisk) {
		this.totPremWarRisk = totPremWarRisk;
	}

	public String getTotPremIssuWarRisk() {
		return totPremIssuWarRisk;
	}

	public void setTotPremIssuWarRisk(String totPremIssuWarRisk) {
		this.totPremIssuWarRisk = totPremIssuWarRisk;
	}

	public String getTotWar() {
		return totWar;
	}

	public void setTotWar(String totWar) {
		this.totWar = totWar;
	}

	public String getGrandTot() {
		return grandTot;
	}

	public void setGrandTot(String grandTot) {
		this.grandTot = grandTot;
	}

	public List<HMApproval> getLhmApproval() {
		return lhmApproval;
	}

	public void setLhmApproval(List<HMApproval> lhmApproval) {
		this.lhmApproval = lhmApproval;
	}

	public String getVesselName() {
		return vesselName;
	}

	public void setVesselName(String vesselName) {
		this.vesselName = vesselName;
	}

	public List<HMApprovalDtlBean> getHmIVList() {
		return hmIVList;
	}

	public void setHmIVList(List<HMApprovalDtlBean> hmIVList) {
		this.hmIVList = hmIVList;
	}

	public List<HMApprovalDtlBean> getHmWarRiskList() {
		return hmWarRiskList;
	}

	public void setHmWarRiskList(List<HMApprovalDtlBean> hmWarRiskList) {
		this.hmWarRiskList = hmWarRiskList;
	}

	public String getTotalHMDtlAmt() {
		return totalHMDtlAmt;
	}

	public void setTotalHMDtlAmt(String totalHMDtlAmt) {
		this.totalHMDtlAmt = totalHMDtlAmt;
	}

	public String getTotalWARDtlAmt() {
		return totalWARDtlAmt;
	}

	public void setTotalWARDtlAmt(String totalWARDtlAmt) {
		this.totalWARDtlAmt = totalWARDtlAmt;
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

	
	
	
}
