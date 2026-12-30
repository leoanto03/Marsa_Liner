package com.feedertech.finance.transaction.accountpayable.consolidatedMsaSummary;

import java.io.Serializable;
import java.util.List;

public class ConsolidatedMsaSummaryBean implements Serializable {
	
	private static final long serialVersionUID = 1L;
	
	private double openingBalanceTc;
	private double openingBalanceBc;
	
	public double getOpeningBalanceTc() {
		return openingBalanceTc;
	}
	public void setOpeningBalanceTc(double openingBalanceTc) {
		this.openingBalanceTc = openingBalanceTc;
	}
	public double getOpeningBalanceBc() {
		return openingBalanceBc;
	}
	public void setOpeningBalanceBc(double openingBalanceBc) {
		this.openingBalanceBc = openingBalanceBc;
	}
	
	private String mdaNo;

	public String getMdaNo() {
		return mdaNo;
	}
	public void setMdaNo(String mdaNo) {
		this.mdaNo = mdaNo;
	}
	
	private List<ConsolidatedMsaSummaryDtlBean> lMdaMonthlyList;
	private List<ConsolidatedMsaSummaryDtlBean> lOtherCostList;
	private List<ConsolidatedMsaSummaryDtlBean> lRemittancePaidList;
	private List<ConsolidatedMsaSummaryDtlBean> lRemittanceReceivedList;
	private List<ConsolidatedMsaSummaryDtlBean> lAgentsCollectionMade;
	private List<ConsolidatedMsaSummaryDtlBean> lDAAccountingList;
	private List<ConsolidatedMsaSummaryDtlBean> lOtherCreditlist;
	private List<ConsolidatedMsaSummaryDtlBean>  lOtherdebitslist;
	private List<ConsolidatedMsaSummaryDtlBean>  lOverDueFreightList;
	private List<ConsolidatedMsaSummaryDtlBean> postPonedList;
	private List<ConsolidatedMsaSummaryDtlBean> lRDAAccountingList;
	private List<ConsolidatedMsaSummaryDtlBean> lPDAAccountingList;
	private List<ConsolidatedMsaSummaryDtlBean> lAgencyMonitoringFeeList;
	private List<ConsolidatedMsaSummaryDtlBean> lExchangeRateList;
	public List<ConsolidatedMsaSummaryDtlBean> lSetOffList;

	public List<ConsolidatedMsaSummaryDtlBean> getlSetOffList() {
		return lSetOffList;
	}
	public void setlSetOffList(List<ConsolidatedMsaSummaryDtlBean> lSetOffList) {
		this.lSetOffList = lSetOffList;
	}
	public List<ConsolidatedMsaSummaryDtlBean> getlAgencyMonitoringFeeList() {
		return lAgencyMonitoringFeeList;
	}
	public void setlAgencyMonitoringFeeList(List<ConsolidatedMsaSummaryDtlBean> lAgencyMonitoringFeeList) {
		this.lAgencyMonitoringFeeList = lAgencyMonitoringFeeList;
	}
	public List<ConsolidatedMsaSummaryDtlBean> getlExchangeRateList() {
		return lExchangeRateList;
	}
	public void setlExchangeRateList(List<ConsolidatedMsaSummaryDtlBean> lExchangeRateList) {
		this.lExchangeRateList = lExchangeRateList;
	}
	public List<ConsolidatedMsaSummaryDtlBean> getlMdaMonthlyList() {
		return lMdaMonthlyList;
	}
	public void setlMdaMonthlyList(List<ConsolidatedMsaSummaryDtlBean> lMdaMonthlyList) {
		this.lMdaMonthlyList = lMdaMonthlyList;
	}
	public List<ConsolidatedMsaSummaryDtlBean> getlOtherCostList() {
		return lOtherCostList;
	}
	public void setlOtherCostList(List<ConsolidatedMsaSummaryDtlBean> lOtherCostList) {
		this.lOtherCostList = lOtherCostList;
	}
	public List<ConsolidatedMsaSummaryDtlBean> getlRemittancePaidList() {
		return lRemittancePaidList;
	}
	public void setlRemittancePaidList(List<ConsolidatedMsaSummaryDtlBean> lRemittancePaidList) {
		this.lRemittancePaidList = lRemittancePaidList;
	}
	public List<ConsolidatedMsaSummaryDtlBean> getlRemittanceReceivedList() {
		return lRemittanceReceivedList;
	}
	public void setlRemittanceReceivedList(List<ConsolidatedMsaSummaryDtlBean> lRemittanceReceivedList) {
		this.lRemittanceReceivedList = lRemittanceReceivedList;
	}
	public List<ConsolidatedMsaSummaryDtlBean> getlAgentsCollectionMade() {
		return lAgentsCollectionMade;
	}
	public void setlAgentsCollectionMade(List<ConsolidatedMsaSummaryDtlBean> lAgentsCollectionMade) {
		this.lAgentsCollectionMade = lAgentsCollectionMade;
	}
	public List<ConsolidatedMsaSummaryDtlBean> getlDAAccountingList() {
		return lDAAccountingList;
	}
	public void setlDAAccountingList(List<ConsolidatedMsaSummaryDtlBean> lDAAccountingList) {
		this.lDAAccountingList = lDAAccountingList;
	}
	public List<ConsolidatedMsaSummaryDtlBean> getlOtherCreditlist() {
		return lOtherCreditlist;
	}
	public void setlOtherCreditlist(List<ConsolidatedMsaSummaryDtlBean> lOtherCreditlist) {
		this.lOtherCreditlist = lOtherCreditlist;
	}
	public List<ConsolidatedMsaSummaryDtlBean> getlOtherdebitslist() {
		return lOtherdebitslist;
	}
	public void setlOtherdebitslist(List<ConsolidatedMsaSummaryDtlBean> lOtherdebitslist) {
		this.lOtherdebitslist = lOtherdebitslist;
	}
	public List<ConsolidatedMsaSummaryDtlBean> getlOverDueFreightList() {
		return lOverDueFreightList;
	}
	public void setlOverDueFreightList(List<ConsolidatedMsaSummaryDtlBean> lOverDueFreightList) {
		this.lOverDueFreightList = lOverDueFreightList;
	}
	public List<ConsolidatedMsaSummaryDtlBean> getPostPonedList() {
		return postPonedList;
	}
	public void setPostPonedList(List<ConsolidatedMsaSummaryDtlBean> postPonedList) {
		this.postPonedList = postPonedList;
	}
	public List<ConsolidatedMsaSummaryDtlBean> getlRDAAccountingList() {
		return lRDAAccountingList;
	}
	public void setlRDAAccountingList(List<ConsolidatedMsaSummaryDtlBean> lRDAAccountingList) {
		this.lRDAAccountingList = lRDAAccountingList;
	}
	public List<ConsolidatedMsaSummaryDtlBean> getlPDAAccountingList() {
		return lPDAAccountingList;
	}
	public void setlPDAAccountingList(List<ConsolidatedMsaSummaryDtlBean> lPDAAccountingList) {
		this.lPDAAccountingList = lPDAAccountingList;
	}
	
	private String agentName;
	private String companyName;

	public String getAgentName() {
		return agentName;
	}
	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}
	public String getCompanyName() {
		return companyName;
	}
	public void setCompanyName(String companyName) {
		this.companyName = companyName;
	}
	
	private String month;
	private String year;

	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}

}
