package com.feedertech.finance.controlscreen.mda;

import java.io.Serializable;
import java.util.List;

import com.feedertech.commercial.bunkerRequest.SelectivityBean;
import com.feedertech.common.util.BasicResultBean;

public class MDAAccountingResultBean extends BasicResultBean implements Serializable {
	private static final long serialVersionUID = 1L;

	private List<MDAAccountingBean> lMdaList;
	private List<MDAAccountingBean> lMdaMonthlyList;
	private List<MDAAccountingBean> lSupplierYearList;
	
	private List<MDAAccountingBean> lSupplierMonthList;


	private List<MDAAccountingDtlBean> lAgentCollectionList;
	private	List<MDAAccountingBean> lMdaAgentList;
	private String userAgent;
	private String userId;
	
	private List<MDAAccountingDtlBean> lOtherCreditList;

	
	private List<MDAAccountingDtlBean> unBudgetedCostList;
	
	private List<SelectivityBean> monthList;
	
	private List<SelectivityBean> yearList;
	
	private List<MDAAccountingDtlBean> lRemittancePaidList;
	private List<MDAAccountingDtlBean> lRemittanceReceivedList;
	private List<MDAAccountingBean>nilMSaList;
	private List<MDAAccountingDtlBean> lOtherdebitslist;
	private List<MDAAccountingBean> postPonedList;
	private List<MDAAccountingDtlBean> lOverDueFreightList;
	private List<MDAAccountingBean> rejectedDAList;
	private List<MDAAccountingDtlBean> lSetOffList;

	
	
	
	

	
	

	public List<MDAAccountingDtlBean> getlSetOffList() {
		return lSetOffList;
	}

	public void setlSetOffList(List<MDAAccountingDtlBean> lSetOffList) {
		this.lSetOffList = lSetOffList;
	}

	public List<MDAAccountingBean> getRejectedDAList() {
		return rejectedDAList;
	}

	public void setRejectedDAList(List<MDAAccountingBean> rejectedDAList) {
		this.rejectedDAList = rejectedDAList;
	}

	public List<MDAAccountingDtlBean> getlOverDueFreightList() {
		return lOverDueFreightList;
	}

	public void setlOverDueFreightList(List<MDAAccountingDtlBean> lOverDueFreightList) {
		this.lOverDueFreightList = lOverDueFreightList;
	}

	public List<MDAAccountingBean> getPostPonedList() {
		return postPonedList;
	}

	public void setPostPonedList(List<MDAAccountingBean> postPonedList) {
		this.postPonedList = postPonedList;
	}

	public List<MDAAccountingDtlBean> getlOtherdebitslist() {
		return lOtherdebitslist;
	}

	public void setlOtherdebitslist(List<MDAAccountingDtlBean> lOtherdebitslist) {
		this.lOtherdebitslist = lOtherdebitslist;
	}

	public List<MDAAccountingDtlBean> getlRemittancePaidList() {
		return lRemittancePaidList;
	}

	public void setlRemittancePaidList(List<MDAAccountingDtlBean> lRemittancePaidList) {
		this.lRemittancePaidList = lRemittancePaidList;
	}

	public List<MDAAccountingDtlBean> getlRemittanceReceivedList() {
		return lRemittanceReceivedList;
	}

	public void setlRemittanceReceivedList(List<MDAAccountingDtlBean> lRemittanceReceivedList) {
		this.lRemittanceReceivedList = lRemittanceReceivedList;
	}

	public List<MDAAccountingBean> getlMdaList() {
		return lMdaList;
	}

	public void setlMdaList(List<MDAAccountingBean> lMdaList) {
		this.lMdaList = lMdaList;
	}

	public List<MDAAccountingBean> getlMdaMonthlyList() {
		return lMdaMonthlyList;
	}

	public void setlMdaMonthlyList(List<MDAAccountingBean> lMdaMonthlyList) {
		this.lMdaMonthlyList = lMdaMonthlyList;
	}

	public List<MDAAccountingDtlBean> getlAgentCollectionList() {
		return lAgentCollectionList;
	}

	public void setlAgentCollectionList(List<MDAAccountingDtlBean> lAgentCollectionList) {
		this.lAgentCollectionList = lAgentCollectionList;
	}

	public List<SelectivityBean> getMonthList() {
		return monthList;
	}

	public void setMonthList(List<SelectivityBean> monthList) {
		this.monthList = monthList;
	}

	public List<SelectivityBean> getYearList() {
		return yearList;
	}

	public void setYearList(List<SelectivityBean> yearList) {
		this.yearList = yearList;
	}

	public List<MDAAccountingDtlBean> getUnBudgetedCostList() {
		return unBudgetedCostList;
	}

	public void setUnBudgetedCostList(List<MDAAccountingDtlBean> unBudgetedCostList) {
		this.unBudgetedCostList = unBudgetedCostList;
	}

	public String getUserAgent() {
		return userAgent;
	}

	public void setUserAgent(String userAgent) {
		this.userAgent = userAgent;
	}

	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public List<MDAAccountingBean> getlMdaAgentList() {
		return lMdaAgentList;
	}

	public void setlMdaAgentList(List<MDAAccountingBean> lMdaAgentList) {
		this.lMdaAgentList = lMdaAgentList;
	}

	public List<MDAAccountingBean> getlSupplierYearList() {
		return lSupplierYearList;
	}

	public void setlSupplierYearList(List<MDAAccountingBean> lSupplierYearList) {
		this.lSupplierYearList = lSupplierYearList;
	}

	public List<MDAAccountingBean> getlSupplierMonthList() {
		return lSupplierMonthList;
	}

	public void setlSupplierMonthList(List<MDAAccountingBean> lSupplierMonthList) {
		this.lSupplierMonthList = lSupplierMonthList;
	}

	public List<MDAAccountingDtlBean> getlOtherCreditList() {
		return lOtherCreditList;
	}

	public void setlOtherCreditList(List<MDAAccountingDtlBean> lOtherCreditList) {
		this.lOtherCreditList = lOtherCreditList;
	}

	public List<MDAAccountingBean> getNilMSaList() {
		return nilMSaList;
	}

	public void setNilMSaList(List<MDAAccountingBean> nilMSaList) {
		this.nilMSaList = nilMSaList;
	}

	public List<MDAAccountingBean> getlMDAAccountingBeanExcel() {
		// TODO Auto-generated method stub
		return null;
	}
	
	private List<MDAAccountingDtlBean> lAgencyMonitoringFeeList;

	public List<MDAAccountingDtlBean> getlAgencyMonitoringFeeList() {
		return lAgencyMonitoringFeeList;
	}

	public void setlAgencyMonitoringFeeList(List<MDAAccountingDtlBean> lAgencyMonitoringFeeList) {
		this.lAgencyMonitoringFeeList = lAgencyMonitoringFeeList;
	}
	
	private List<MDAAccountingBean> dataList;

    public List<MDAAccountingBean> getDataList() {
		return dataList;
	}

	public void setDataList(List<MDAAccountingBean> dataList) {
		this.dataList = dataList;
	}
	
	
	private String fileName;
	private String filePath;

	public String getFileName() {
		return fileName;
	}

	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	public String getFilePath() {
		return filePath;
	}

	public void setFilePath(String filePath) {
		this.filePath = filePath;
	}

	 
}