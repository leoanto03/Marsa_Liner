package com.feedertech.operations.vesselapproval;

import java.io.Serializable;
import java.util.List;

import com.feedertech.commercial.insurance.AllocationTypeBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class VesselApprovalResultBean extends BasicResultBean implements Serializable {

	private static final long serialVersionUID = 1L;

	private List<VesselMasterBean> lvesselApprovalBean;

	private List<AllocationTypeBean> lAllocationTypeBean;

	private VesselMasterBean vesselMasterBean;

	private VACharterHireHDRBean charterHireHDRBean;
	private VACharterHireStmtBean objCharterHireStmtBean;

	private List<VACharterHireStmtBean> charterHireStmtBean;
	

	private List<VAInsuranceBean> lVAInsuranceBean;
	private List<VACharterHireHDRBean> lvesselApprovalHDRBean;
	private List<VACharterHireStmtBean> lvesselApprovalChartHireStmtBean;
	
	private List<SelectivityBean> currencyList;
	private List<SelectivityBean> insuranceTypeList;
	private List<SelectivityBean> charterList;
	private List<SelectivityBean> charterNameList;
	private List<SelectivityBean> accountList;
	private List<Integer> sMonths;
	private List<Integer> sDays;
	private List<SelectivityBean> periodTypes;
	
	private String fileName;

	public VesselMasterBean getVesselMasterBean() {
		return vesselMasterBean;
	}

	public void setVesselMasterBean(VesselMasterBean vesselMasterBean) {
		this.vesselMasterBean = vesselMasterBean;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<VesselMasterBean> getLvesselApprovalBean() {
		return lvesselApprovalBean;
	}

	public void setLvesselApprovalBean(List<VesselMasterBean> lvesselApprovalBean) {
		this.lvesselApprovalBean = lvesselApprovalBean;
	}

	public List<VAInsuranceBean> getlVAInsuranceBean() {
		return lVAInsuranceBean;
	}

	public void setlVAInsuranceBean(List<VAInsuranceBean> lVAInsuranceBean) {
		this.lVAInsuranceBean = lVAInsuranceBean;
	}

	public List<AllocationTypeBean> getlAllocationTypeBean() {
		return lAllocationTypeBean;
	}

	public void setlAllocationTypeBean(List<AllocationTypeBean> lAllocationTypeBean) {
		this.lAllocationTypeBean = lAllocationTypeBean;
	}

	public VACharterHireHDRBean getCharterHireHDRBean() {
		return charterHireHDRBean;
	}

	public void setCharterHireHDRBean(VACharterHireHDRBean charterHireHDRBean) {
		this.charterHireHDRBean = charterHireHDRBean;
	}

	public List<Integer> getsMonths() {
		return sMonths;
	}

	public void setsMonths(List<Integer> sMonths) {
		this.sMonths = sMonths;
	}

	public List<Integer> getsDays() {
		return sDays;
	}

	public void setsDays(List<Integer> sDays) {
		this.sDays = sDays;
	}

	public List<SelectivityBean> getPeriodTypes() {
		return periodTypes;
	}

	public void setPeriodTypes(List<SelectivityBean> periodTypes) {
		this.periodTypes = periodTypes;
	}

	public List<SelectivityBean> getCurrencyList() {
		return currencyList;
	}

	public void setCurrencyList(List<SelectivityBean> currencyList) {
		this.currencyList = currencyList;
	}

	public List<SelectivityBean> getInsuranceTypeList() {
		return insuranceTypeList;
	}

	public void setInsuranceTypeList(List<SelectivityBean> insuranceTypeList) {
		this.insuranceTypeList = insuranceTypeList;
	}

	public List<SelectivityBean> getCharterList() {
		return charterList;
	}

	public void setCharterList(List<SelectivityBean> charterList) {
		this.charterList = charterList;
	}

	public List<SelectivityBean> getAccountList() {
		return accountList;
	}

	public void setAccountList(List<SelectivityBean> accountList) {
		this.accountList = accountList;
	}

	public List<VACharterHireStmtBean> getCharterHireStmtBean() {
		return charterHireStmtBean;
	}

	public void setCharterHireStmtBean(List<VACharterHireStmtBean> charterHireStmtBean) {
		this.charterHireStmtBean = charterHireStmtBean;
	}

	public List<SelectivityBean> getCharterNameList() {
		return charterNameList;
	}

	public void setCharterNameList(List<SelectivityBean> charterNameList) {
		this.charterNameList = charterNameList;
	}

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public List<VACharterHireHDRBean> getLvesselApprovalHDRBean() {
		return lvesselApprovalHDRBean;
	}

	public void setLvesselApprovalHDRBean(List<VACharterHireHDRBean> lvesselApprovalHDRBean) {
		this.lvesselApprovalHDRBean = lvesselApprovalHDRBean;
	}

	public VACharterHireStmtBean getObjCharterHireStmtBean() {
		return objCharterHireStmtBean;
	}

	public void setObjCharterHireStmtBean(VACharterHireStmtBean objCharterHireStmtBean) {
		this.objCharterHireStmtBean = objCharterHireStmtBean;
	}

	public List<VACharterHireStmtBean> getLvesselApprovalChartHireStmtBean() {
		return lvesselApprovalChartHireStmtBean;
	}

	public void setLvesselApprovalChartHireStmtBean(List<VACharterHireStmtBean> lvesselApprovalChartHireStmtBean) {
		this.lvesselApprovalChartHireStmtBean = lvesselApprovalChartHireStmtBean;
	}

}
