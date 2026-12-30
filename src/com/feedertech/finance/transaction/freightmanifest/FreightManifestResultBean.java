package com.feedertech.finance.transaction.freightmanifest;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

import com.feedertech.common.model.CommonUtilityBean;
import com.feedertech.common.util.BasicResultBean;

public class FreightManifestResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<FreightManifestReportBean> lFreightManifestReportBean;
	 
	private List<FreightManifestReportBean> dynamicConList1;
	private FreightManifestReportBean freightManifestReportBean;
	private ArrayList totalList = new ArrayList();
	private ArrayList slotList = new ArrayList();
	private ArrayList slotTotal = new ArrayList();
	private ArrayList loadingList = new ArrayList();
	private ArrayList portList = new ArrayList();
	private ArrayList containerList = new ArrayList();
	private ArrayList dynamicConList = new ArrayList();
	private double generalInvAmount;
	private List<CommonUtilityBean>  lgeneralinvoiceDetail;

	private List<FreightManifestReportBean> reverseList;
	private List<FreightManifestReportBean> reverseList1;
	private List<FreightManifestReportBean> groupInvCAList;
	private double debitnoteAmt;
	private List<CommonUtilityBean>  debitnoteDetails;
	
	
	private List<FreightManifestBean> ccgList;
	private List<FreightManifestBean> giAmtList;
	private List<FreightManifestBean> unbillList;
	private List<FreightManifestBean> giAmtListpol;
	private List<FreightManifestBean> swapList;
	private String ccgPol;
	private String iwcsPol;
	private String portWisePol;
	private List<FreightManifestBean> iwcsList;
	private List<FreightManifestBean> portWiseList;
	private List<FreightManifestBean> vesselNameList;
	private List<FreightManifestBean> mloList;
	/*
	 * private List subTotal;
	 * 
	 * private List grandTotal;
	 * 
	 * private List grandTotal1;
	 */

	// ArrayList quantityList = new ArrayList();

	public double getDebitnoteAmt() {
		return debitnoteAmt;
	}

	public void setDebitnoteAmt(double debitnoteAmt) {
		this.debitnoteAmt = debitnoteAmt;
	}

	public List<CommonUtilityBean> getDebitnoteDetails() {
		return debitnoteDetails;
	}

	public void setDebitnoteDetails(List<CommonUtilityBean> debitnoteDetails) {
		this.debitnoteDetails = debitnoteDetails;
	}

	public List<FreightManifestReportBean> getlFreightManifestReportBean() {
		return lFreightManifestReportBean;
	}

	public List<FreightManifestReportBean> getDynamicConList1() {
		return dynamicConList1;
	}

	public void setDynamicConList1(List<FreightManifestReportBean> dynamicConList1) {
		this.dynamicConList1 = dynamicConList1;
	}

	public void setlFreightManifestReportBean(List<FreightManifestReportBean> lFreightManifestReportBean) {
		this.lFreightManifestReportBean = lFreightManifestReportBean;
	}

	public FreightManifestReportBean getFreightManifestReportBean() {
		return freightManifestReportBean;
	}

	public void setFreightManifestReportBean(FreightManifestReportBean freightManifestReportBean) {
		this.freightManifestReportBean = freightManifestReportBean;
	}

	public ArrayList getTotalList() {
		return totalList;
	}

	public void setTotalList(ArrayList totalList) {
		this.totalList = totalList;
	}

	public ArrayList getSlotList() {
		return slotList;
	}
	
	private List<Map<String, Object>> revenueList;
	private Set<String> activeChargeColumns;

	public List<Map<String, Object>> getRevenueList() {
	    return revenueList;
	}

	public void setRevenueList(List<Map<String, Object>> revenueList) {
	    this.revenueList = revenueList;
	}

	public void setSlotList(ArrayList slotList) {
		this.slotList = slotList;
	}

	public ArrayList getSlotTotal() {
		return slotTotal;
	}

	public void setSlotTotal(ArrayList slotTotal) {
		this.slotTotal = slotTotal;
	}

	public ArrayList getLoadingList() {
		return loadingList;
	}

	public void setLoadingList(ArrayList loadingList) {
		this.loadingList = loadingList;
	}

	public ArrayList getPortList() {
		return portList;
	}

	public void setPortList(ArrayList portList) {
		this.portList = portList;
	}

	public ArrayList getDynamicConList() {
		return dynamicConList;
	}

	public void setDynamicConList(ArrayList dynamicConList) {
		this.dynamicConList = dynamicConList;
	}

	public ArrayList getContainerList() {
		return containerList;
	}

	public void setContainerList(ArrayList containerList) {
		this.containerList = containerList;
	}

	public String getListSize2() {
		return String.valueOf(getLoadingList().size());
	}

	public double getGeneralInvAmount() {
		return generalInvAmount;
	}

	public void setGeneralInvAmount(double generalInvAmount) {
		this.generalInvAmount = generalInvAmount;
	}

	public List<CommonUtilityBean> getLgeneralinvoiceDetail() {
		return lgeneralinvoiceDetail;
	}

	public void setLgeneralinvoiceDetail(List<CommonUtilityBean> lgeneralinvoiceDetail) {
		this.lgeneralinvoiceDetail = lgeneralinvoiceDetail;
	}

	public List<FreightManifestReportBean> getReverseList() {
		return reverseList;
	}

	public void setReverseList(List<FreightManifestReportBean> reverseList) {
		this.reverseList = reverseList;
	}

	public List<FreightManifestReportBean> getReverseList1() {
		return reverseList1;
	}

	public void setReverseList1(List<FreightManifestReportBean> reverseList1) {
		this.reverseList1 = reverseList1;
	}

	public List<FreightManifestReportBean> getGroupInvCAList() {
		return groupInvCAList;
	}

	public void setGroupInvCAList(List<FreightManifestReportBean> groupInvCAList) {
		this.groupInvCAList = groupInvCAList;
	}

	public List<FreightManifestBean> getCcgList() {
		return ccgList;
	}

	public void setCcgList(List<FreightManifestBean> ccgList) {
		this.ccgList = ccgList;
	}

	public List<FreightManifestBean> getGiAmtList() {
		return giAmtList;
	}

	public void setGiAmtList(List<FreightManifestBean> giAmtList) {
		this.giAmtList = giAmtList;
	}

	public List<FreightManifestBean> getUnbillList() {
		return unbillList;
	}

	public void setUnbillList(List<FreightManifestBean> unbillList) {
		this.unbillList = unbillList;
	}

	public List<FreightManifestBean> getGiAmtListpol() {
		return giAmtListpol;
	}

	public void setGiAmtListpol(List<FreightManifestBean> giAmtListpol) {
		this.giAmtListpol = giAmtListpol;
	}

	public List<FreightManifestBean> getSwapList() {
		return swapList;
	}

	public void setSwapList(List<FreightManifestBean> swapList) {
		this.swapList = swapList;
	}

	public String getCcgPol() {
		return ccgPol;
	}

	public void setCcgPol(String ccgPol) {
		this.ccgPol = ccgPol;
	}

	public String getIwcsPol() {
		return iwcsPol;
	}

	public void setIwcsPol(String iwcsPol) {
		this.iwcsPol = iwcsPol;
	}

	public String getPortWisePol() {
		return portWisePol;
	}

	public void setPortWisePol(String portWisePol) {
		this.portWisePol = portWisePol;
	}

	public List<FreightManifestBean> getIwcsList() {
		return iwcsList;
	}

	public void setIwcsList(List<FreightManifestBean> iwcsList) {
		this.iwcsList = iwcsList;
	}

	public List<FreightManifestBean> getPortWiseList() {
		return portWiseList;
	}

	public void setPortWiseList(List<FreightManifestBean> portWiseList) {
		this.portWiseList = portWiseList;
	}

	public List<FreightManifestBean> getVesselNameList() {
		return vesselNameList;
	}

	public void setVesselNameList(List<FreightManifestBean> vesselNameList) {
		this.vesselNameList = vesselNameList;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	public List<FreightManifestBean> getMloList() {
		return mloList;
	}

	public void setMloList(List<FreightManifestBean> mloList) {
		this.mloList = mloList;
	}

	public Set<String> getActiveChargeColumns() {
		return activeChargeColumns;
	}

	public void setActiveChargeColumns(Set<String> activeChargeColumns) {
		this.activeChargeColumns = activeChargeColumns;
	}

}
