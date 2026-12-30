package com.feedertech.finance.controlscreen.customer;

import java.util.List;

public class CustomerMasterCategoryDtlBean {
	
	private String customId;
	private String fromDate;
	private String toDate;
	private String customer_category;
	private List<CustomerMasterCategoryDtlBean> customerCategoryList;
	private List<CustomerMasterCategoryDtlBean> lCustomerCategory;
	private String Success;
	private String message;
	
	
	
	
	
	
	
	
	
	/**
	 * @return the lCustomerCategory
	 */
	public List<CustomerMasterCategoryDtlBean> getlCustomerCategory() {
		return lCustomerCategory;
	}
	/**
	 * @param lCustomerCategory the lCustomerCategory to set
	 */
	public void setlCustomerCategory(List<CustomerMasterCategoryDtlBean> lCustomerCategory) {
		this.lCustomerCategory = lCustomerCategory;
	}
	/**
	 * @return the message
	 */
	public String getMessage() {
		return message;
	}
	/**
	 * @param message the message to set
	 */
	public void setMessage(String message) {
		this.message = message;
	}
	/**
	 * @return the success
	 */
	public String getSuccess() {
		return Success;
	}
	/**
	 * @param success the success to set
	 */
	public void setSuccess(String success) {
		Success = success;
	}
	/**
	 * @return the customerCategoryList
	 */
	public List<CustomerMasterCategoryDtlBean> getCustomerCategoryList() {
		return customerCategoryList;
	}
	/**
	 * @param customerCategoryList the customerCategoryList to set
	 */
	public void setCustomerCategoryList(List<CustomerMasterCategoryDtlBean> customerCategoryList) {
		this.customerCategoryList = customerCategoryList;
	}
	/**
	 * @return the customId
	 */
	public String getCustomId() {
		return customId;
	}
	/**
	 * @param customId the customId to set
	 */
	public void setCustomId(String customId) {
		this.customId = customId;
	}
	/**
	 * @return the fromDate
	 */
	public String getFromDate() {
		return fromDate;
	}
	/**
	 * @param fromDate the fromDate to set
	 */
	public void setFromDate(String fromDate) {
		this.fromDate = fromDate;
	}
	/**
	 * @return the toDate
	 */
	public String getToDate() {
		return toDate;
	}
	/**
	 * @param toDate the toDate to set
	 */
	public void setToDate(String toDate) {
		this.toDate = toDate;
	}
	/**
	 * @return the customer_category
	 */
	public String getCustomer_category() {
		return customer_category;
	}
	/**
	 * @param customer_category the customer_category to set
	 */
	public void setCustomer_category(String customer_category) {
		this.customer_category = customer_category;
	}
	
	
	

}
