package com.feedertech.salesmktg.swapdeclarationNew;

import java.util.List;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.model.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;
import com.feedertech.salesmktg.swapmaster.SwapMasterBean;

public class SwapDeclarationResultBeanNew extends BasicResultBean {
	
	private SwapDeclarationBeanNew swapDecBean;
	private List<SwapDeclarationBeanNew> swapDecList;
	private List<SelectivityBean> cyclesList;
	private List<SelectivityBean> partnersList;
	private List<CommonUtilityBean> secList;
	private List<SelectivityBean> voyList;
	private SwapMasterBean masterBean;
	private List<CommonUtilityBean> secListNew;
	private List<SelectivityBean> voyageListGfs;
	private List<SelectivityBean> voyageListNonGfs;
	private List<SelectivityBean> portList;
	private List<SelectivityBean> portListNew;
	private String cycleTo;
	private String jvNo;
	
	
	public String getJvNo() {
		return jvNo;
	}
	public void setJvNo(String jvNo) {
		this.jvNo = jvNo;
	}
	public String getCycleTo() {
		return cycleTo;
	}
	public void setCycleTo(String cycleTo) {
		this.cycleTo = cycleTo;
	}
	public List<SelectivityBean> getPortListNew() {
		return portListNew;
	}
	public void setPortListNew(List<SelectivityBean> portListNew) {
		this.portListNew = portListNew;
	}
	public List<SelectivityBean> getPortList() {
		return portList;
	}
	public void setPortList(List<SelectivityBean> portList) {
		this.portList = portList;
	}
	public List<SelectivityBean> getVoyageListGfs() {
		return voyageListGfs;
	}
	public void setVoyageListGfs(List<SelectivityBean> voyageListGfs) {
		this.voyageListGfs = voyageListGfs;
	}
	public List<SelectivityBean> getVoyageListNonGfs() {
		return voyageListNonGfs;
	}
	public void setVoyageListNonGfs(List<SelectivityBean> voyageListNonGfs) {
		this.voyageListNonGfs = voyageListNonGfs;
	}
	public List<CommonUtilityBean> getSecListNew() {
		return secListNew;
	}
	public void setSecListNew(List<CommonUtilityBean> secListNew) {
		this.secListNew = secListNew;
	}
	public SwapMasterBean getMasterBean() {
		return masterBean;
	}
	public void setMasterBean(SwapMasterBean masterBean) {
		this.masterBean = masterBean;
	}
	public List<SelectivityBean> getVoyList() {
		return voyList;
	}
	public void setVoyList(List<SelectivityBean> voyList) {
		this.voyList = voyList;
	}
	public List<SelectivityBean> getCyclesList() {
		return cyclesList;
	}
	public void setCyclesList(List<SelectivityBean> cyclesList) {
		this.cyclesList = cyclesList;
	}
	public List<SelectivityBean> getPartnersList() {
		return partnersList;
	}
	public void setPartnersList(List<SelectivityBean> partnersList) {
		this.partnersList = partnersList;
	}
	public SwapDeclarationBeanNew getSwapDecBean() {
		return swapDecBean;
	}
	public void setSwapDecBean(SwapDeclarationBeanNew swapDecBean) {
		this.swapDecBean = swapDecBean;
	}
	public List<SwapDeclarationBeanNew> getSwapDecList() {
		return swapDecList;
	}
	public void setSwapDecList(List<SwapDeclarationBeanNew> swapDecList) {
		this.swapDecList = swapDecList;
	}
	public List<CommonUtilityBean> getSecList() {
		return secList;
	}
	public void setSecList(List<CommonUtilityBean> secList) {
		this.secList = secList;
	}
	
	

}
