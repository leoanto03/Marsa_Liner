package com.feedertech.financial.collectionforecast;

import java.util.List;
import java.util.Map;

import com.feedertech.common.util.BasicResultBean;
import com.feedertech.finance.reports.receivable.SOACustomerBean;
import com.feedertech.reports.finance.generalLedger.GeneralLedgerBean;

@SuppressWarnings("serial")
public class CollectionForecastResultBean extends BasicResultBean {
	
	private List<GeneralLedgerBean> lGeneralLedgerList;
	private List<GeneralLedgerBean> lGeneralLedgerAHList;
	
	private List<CollectionForecastBean> amtList;
	
	private List<CollectionForecastBean> singleCustList;
	
	private List<String> cusList;
	
	private String fromDate;
	
	private Integer sortBy;
	private String   company;
	private String custname;
	private String date;
	
	

	public String getCustname() {
		return custname;
	}

	public void setCustname(String custname) {
		this.custname = custname;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	private List<SOACustomerBean> soaCustBean;

	public String getFromDate() {
		return fromDate;
	}

	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}

	public List<String> getCusList() {
		return cusList;
	}

	public void setCusList(List<String> cusList) {
		this.cusList = cusList;
	}

	private List <String> headerList; 
	
	List<CollectionForecastBean> customerNameList;
	
	public List<CollectionForecastBean> getCustomerNameList() {
		return customerNameList;
	}

	public void setCustomerNameList(List<CollectionForecastBean> customerNameList) {
		this.customerNameList = customerNameList;
	}

	public List<String> getHeaderList() {
		return headerList;
	}

	public void setHeaderList(List<String> headerList) {
		this.headerList = headerList;
	}

	public List<CollectionForecastBean> getAmtList() {
		return amtList;
	}

	public void setAmtList(List<CollectionForecastBean> amtList) {
		this.amtList = amtList;
	}

	private CollectionForecastBean bean;
	
	public CollectionForecastBean getBean() {
		return bean;
	}

	public void setBean(CollectionForecastBean bean) {
		this.bean = bean;
	}

	private List<Map<String, Double>> list;
	private Map<String, Double> totalAmt;
	private List<String> customerList;
	List<Map<String, Double>> collectionForecastBean;

	public List<Map<String, Double>> getCollectionForecastBean() {
		return collectionForecastBean;
	}

	public void setCollectionForecastBean(
			List<Map<String, Double>> collectionForecastBean) {
		this.collectionForecastBean = collectionForecastBean;
	}

	public List<String> getCustomerList() {
		return customerList;
	}

	public void setCustomerList(List<String> customerList) {
		this.customerList = customerList;
	}

	public Map<String, Double> getTotalAmt() {
		return totalAmt;
	}

	public void setTotalAmt(Map<String, Double> totalAmt) {
		this.totalAmt = totalAmt;
	}

	public List<Map<String, Double>> getList() {
		return list;
	}

	public void setList(List<Map<String, Double>> list) {
		this.list = list;
	}

	public List<CollectionForecastBean> getSingleCustList() {
		return singleCustList;
	}

	public void setSingleCustList(List<CollectionForecastBean> singleCustList) {
		this.singleCustList = singleCustList;
	}

	public Integer getSortBy() {
		return sortBy;
	}

	public void setSortBy(Integer sortBy) {
		this.sortBy = sortBy;
	}

	public String getCompany() {
		return company;
	}

	public void setCompany(String company) {
		this.company = company;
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

	public List<SOACustomerBean> getSoaCustBean() {
		return soaCustBean;
	}

	public void setSoaCustBean(List<SOACustomerBean> soaCustBean) {
		this.soaCustBean = soaCustBean;
	}

	
	
}
